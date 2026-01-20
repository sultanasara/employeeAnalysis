package com.test;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class DemoTest {

    @Test
   public void displayTest() {
        Demo d = new Demo();
        assertEquals("welcome to unit testin", d.display());
    }
}
