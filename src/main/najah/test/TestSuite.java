package main.najah.test;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("All App Tests")
@SelectClasses({
    TestCalculator.class,
    TestProduct.class,
    TestUserService.class,
    TestRecipeBook.class
})
public class TestSuite {
}
