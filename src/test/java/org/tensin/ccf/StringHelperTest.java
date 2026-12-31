package org.tensin.ccf;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class StringHelperTest {

    @Test
    public void replaceWithValue() {
        String result = StringHelper.replace("hello ${name}", "${name}", "world");
        assertEquals("hello world", result);
    }

    @Test
    public void replaceWithNull() {
        String result = StringHelper.replace("hello ${name}", "${name}", null);
        assertEquals("hello ", result);
    }

    @Test
    public void replaceWithEmpty() {
        String result = StringHelper.replace("hello ${name}", "${name}", "");
        assertEquals("hello ", result);
    }

    @Test
    public void replaceWithLiteralNull() {
        String result = StringHelper.replace("hello ${name}", "${name}", "null");
        assertEquals("hello ", result);
    }
}