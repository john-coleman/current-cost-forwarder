package org.tensin.ccf.model;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class AbstractCurrentCostTest {

    @Test(expected = NullPointerException.class)
    public void convertTimeNull() {
        AbstractCurrentCost.convertTime(null);
    }

    @Test
    public void convertTimeValid() {
        long result = AbstractCurrentCost.convertTime("01:30:45");
        assertEquals(true, result > 0);
    }

    @Test
    public void convertTimeInvalidReturnsZero() {
        long result = AbstractCurrentCost.convertTime("invalid");
        assertEquals(0L, result);
    }

    @Test
    public void convertTimeEmptyString() {
        long result = AbstractCurrentCost.convertTime("");
        assertEquals(0L, result);
    }
}