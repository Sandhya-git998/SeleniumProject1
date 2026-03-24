package TESTNG;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Tng1 {

    @BeforeMethod
    public void pre_req1() {
        System.out.println("login");
    }

    @Test
    public void tc005() {
        System.out.println("tc1");
        Assert.assertTrue(false);   // This test FAILS
    }

    @Test(dependsOnMethods = "tc005")
    public void tc006() {
        System.out.println("tc2 prints after tc1");
    }

    @Test(priority = 1)
    public void tc007() {
        System.out.println("tc2");
    }

    @AfterMethod
    public void logout1() {
        System.out.println("login");
    }
}