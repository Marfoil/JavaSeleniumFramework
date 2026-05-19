package core.extensions;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactoryFinder;
import org.openqa.selenium.support.pagefactory.ByAll;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;


/**
 * Custom {@code FindAll} extension, allows to use the locators:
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
@PageFactoryFinder(FindAllExtended.FindByCustomBuilder.class)
public @interface FindAllExtended {
    FindByExtended[] value();

    class FindByCustomBuilder extends FindByBase {

        @Override
        public By buildIt(Object annotation, Field field) {
            FindAllExtended findBys = (FindAllExtended)annotation;
            this.assertValidFindAll(findBys);
            FindByExtended[] findByArray = findBys.value();
            By[] byArray = new By[findByArray.length];

            for(int i = 0; i < findByArray.length; ++i) {
                byArray[i] = this.buildByFromFindBy(findByArray[i]);
            }

            return new ByAll(byArray);
        }
    }
}
