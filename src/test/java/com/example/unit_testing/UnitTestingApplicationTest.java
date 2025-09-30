package com.example.unit_testing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UnitTestingApplicationTest {

    @Test
    void add() {
        UnitTestingApplication obj = new UnitTestingApplication();
        assertEquals(30,obj.add(10 , 20));
    }
}