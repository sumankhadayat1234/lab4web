package com.example.unit.test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UnitTestApplicationTest {

    @Test
    void add() {
        UnitTestApplication x = new UnitTestApplication();
        assertEquals(x.add(6,5),10);
    }
}
