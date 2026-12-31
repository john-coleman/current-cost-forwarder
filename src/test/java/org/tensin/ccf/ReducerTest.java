package org.tensin.ccf;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class ReducerTest {

    @Test
    public void renderNegative() {
        assertFalse(Reducer.render(-1));
    }

    @Test
    public void renderZero() {
        assertTrue(Reducer.render(0));
    }

    @Test
    public void renderSeuil() {
        assertTrue(Reducer.render(1));
        assertTrue(Reducer.render(2));
        assertTrue(Reducer.render(10));
        assertTrue(Reducer.render(15));
        assertTrue(Reducer.render(50));
        assertTrue(Reducer.render(100));
    }

    @Test
    public void renderMultipleOfHundred() {
        assertTrue(Reducer.render(100));
        assertTrue(Reducer.render(200));
        assertTrue(Reducer.render(1000));
    }

    @Test
    public void renderNotRenderable() {
        assertFalse(Reducer.render(13));
        assertFalse(Reducer.render(101));
        assertFalse(Reducer.render(199));
    }
}