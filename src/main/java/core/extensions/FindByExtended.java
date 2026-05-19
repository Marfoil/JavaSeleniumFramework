package core.extensions;

import org.openqa.selenium.By;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactoryFinder;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;


/**
 * Custom {@code FindBy} extension, allows to use the locators:
 * <blockquote><pre>
 * '@FindByExtended(dataTestId = "<locator>")
 * '@FindByExtended(partialDataTestId = "<locator>")
 * '@FindByExtended(partialClassName = "<locator>")
 * </pre></blockquote>
 * @see     core.extensions.FindAllExtended
 * @see     core.extensions.FindByBase
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@PageFactoryFinder(FindByExtended.FindByCustomBuilder.class)
public @interface FindByExtended {
    How how() default How.UNSET;

    String using() default "";

    String id() default "";

    String name() default "";

    String className() default "";

    String css() default "";

    String tagName() default "";

    String linkText() default "";

    String partialLinkText() default "";

    String xpath() default "";

    /**
     * Custom {@code How} extension, equivalent to:
     * <blockquote><pre>
     * driver.findElement(By.xpath("//*[@data-testid='%s']")
     * driver.findElements(By.xpath("//*[@data-testid='%s']")
     * </pre></blockquote>
     * @see     FindByExtended#partialDataTestId
     * @see     FindByExtended#partialClassName
     */
    String dataTestId() default "";

    /**
     * Custom {@code How} extension, equivalent to:
     * <blockquote><pre>
     * driver.findElement(By.xpath("//*[contains(@data-testid, '%s')]")
     * driver.findElements(By.xpath("//*[contains(@data-testid, '%s')]")
     * </pre></blockquote>
     * @see     FindByExtended#dataTestId
     * @see     FindByExtended#partialClassName
     */
    String partialDataTestId() default "";

    /**
     * Custom {@code How} extension, equivalent to:
     * <blockquote><pre>
     * driver.findElement(By.xpath("//*[contains(@class, '%s')]")
     * driver.findElements(By.xpath("//*[contains(@class, '%s')]")
     * </pre></blockquote>
     * @see     FindByExtended#dataTestId
     * @see     FindByExtended#partialDataTestId
     */
    String partialClassName() default "";

    class FindByCustomBuilder extends FindByBase {

        @Override
        public By buildIt(Object annotation, Field field) {
            FindByExtended findBy = (FindByExtended)annotation;
            this.assertValidFindBy(findBy);
            By ans = buildByFromShortFindBy(findBy);
            if (ans == null) {
                ans = this.buildByFromLongFindBy(findBy);
            }

            return ans;
        }
    }
}
