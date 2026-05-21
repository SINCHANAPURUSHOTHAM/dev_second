package com.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleTest {

    @Test
    public void testAddition() {

        int a = 10;
        int b = 20;

        Assert.assertEquals(a + b, 30);

        System.out.println("Test Passed");
    }
}