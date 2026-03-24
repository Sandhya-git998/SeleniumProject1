package JUNITPackage;

import org.junit.Test;
import org.junit.Assert;

import org.junit.Before;
import org.junit.After;

public class Test_without_main {

    @Before
    public void tc001() {
        System.out.println("before every test case");
    }

    @Test
    public void tc002() {
        System.out.println("test case");
    }
    
    @Test
    public void tc003() {
        System.out.println("test case");
        Assert.assertEquals("message","actual","expected");        
    }

    @After
    public void tc004() {
        System.out.println("after every test case");
    }
}

