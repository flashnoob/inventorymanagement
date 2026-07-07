package com.sachin.InventorySystem;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void twoPlusTwoEqualsFour() {
        var calc=new Calculator();
      assertNotEquals(3,calc.add(1,2));

        assertNotEquals(3,calc.add(1,2));



    }

    @AfterEach
    void cleanup() {
        System.out.println("test");
    }
}