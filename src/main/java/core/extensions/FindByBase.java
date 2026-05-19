package core.extensions;

import core.extensions.by.ByExtended;
import org.openqa.selenium.By;
import org.openqa.selenium.support.AbstractFindByBuilder;

import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;

public class FindByBase extends AbstractFindByBuilder  {
    protected void assertValidFindBy(FindByExtended findBy) {
        if (findBy.how() != null && findBy.using() == null) {
            throw new IllegalArgumentException("If you set the 'how' property, you must also set 'using'");
        } else {
            Set<String> finders = new HashSet<>();
            if (!"".equals(findBy.using())) {
                finders.add("how: " + findBy.using());
            }

            if (!"".equals(findBy.className())) {
                finders.add("class name:" + findBy.className());
            }

            if (!"".equals(findBy.css())) {
                finders.add("css:" + findBy.css());
            }

            if (!"".equals(findBy.id())) {
                finders.add("id: " + findBy.id());
            }

            if (!"".equals(findBy.linkText())) {
                finders.add("link text: " + findBy.linkText());
            }

            if (!"".equals(findBy.name())) {
                finders.add("name: " + findBy.name());
            }

            if (!"".equals(findBy.partialLinkText())) {
                finders.add("partial link text: " + findBy.partialLinkText());
            }

            if (!"".equals(findBy.tagName())) {
                finders.add("tag name: " + findBy.tagName());
            }

            if (!"".equals(findBy.xpath())) {
                finders.add("xpath: " + findBy.xpath());
            }

            if (!"".equals(findBy.dataTestId())) {
                finders.add("data-testid: " + findBy.dataTestId());
            }

            if (!"".equals(findBy.partialDataTestId())) {
                finders.add("partial data-testid: " + findBy.partialDataTestId());
            }

            if (!"".equals(findBy.partialClassName())) {
                finders.add("partial className: " + findBy.partialClassName());
            }

            if (finders.size() > 1) {
                throw new IllegalArgumentException(String.format("You must specify at most one location strategy. Number found: %d (%s)", finders.size(), finders));
            }
        }
    }

    @Override
    public By buildIt(Object annotation, Field field) {
        return null;
    }

    protected By buildByFromShortFindBy(FindByExtended findBy) {
        if (!"".equals(findBy.className())) {
            return By.className(findBy.className());
        } else if (!"".equals(findBy.css())) {
            return By.cssSelector(findBy.css());
        } else if (!"".equals(findBy.id())) {
            return By.id(findBy.id());
        } else if (!"".equals(findBy.linkText())) {
            return By.linkText(findBy.linkText());
        } else if (!"".equals(findBy.name())) {
            return By.name(findBy.name());
        } else if (!"".equals(findBy.partialLinkText())) {
            return By.partialLinkText(findBy.partialLinkText());
        } else if (!"".equals(findBy.tagName())) {
            return By.tagName(findBy.tagName());
        } else if (!"".equals(findBy.dataTestId())) {
            return ByExtended.dataTestId(findBy.dataTestId());
        } else if (!"".equals(findBy.partialDataTestId())) {
            return ByExtended.partialDataTestId(findBy.partialDataTestId());
        } else if (!"".equals(findBy.partialClassName())) {
            return ByExtended.partialClassName(findBy.partialClassName());
        } else {
            return !"".equals(findBy.xpath()) ? By.xpath(findBy.xpath()) : null;
        }
    }

    protected By buildByFromLongFindBy(FindByExtended findBy) {
        return findBy.how().buildBy(findBy.using());
    }


    protected void assertValidFindAll(FindAllExtended findBys) {
        FindByExtended[] var2 = findBys.value();

        for (FindByExtended findBy : var2) {
            this.assertValidFindBy(findBy);
        }
    }

    protected By buildByFromFindBy(FindByExtended findBy) {
        this.assertValidFindBy(findBy);
        By ans = this.buildByFromShortFindBy(findBy);
        if (ans == null) {
            ans = this.buildByFromLongFindBy(findBy);
        }

        return ans;
    }
}
