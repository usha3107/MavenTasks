package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleTest {

    @Test
    public void verifyMavenTest() {
        Assert.assertEquals(2 + 3, 5);
        System.out.println("TestNG is working!");
    }
}