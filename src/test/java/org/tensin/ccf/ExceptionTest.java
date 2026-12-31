package org.tensin.ccf;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class ExceptionTest {

    @Test
    public void ccfExceptionDefault() {
        CCFException e = new CCFException();
        assertNull(e.getMessage());
    }

    @Test
    public void ccfExceptionMessage() {
        CCFException e = new CCFException("test message");
        assertEquals("test message", e.getMessage());
    }

    @Test
    public void ccfExceptionCause() {
        Throwable cause = new RuntimeException("root cause");
        CCFException e = new CCFException(cause);
        assertEquals(cause, e.getCause());
    }

    @Test
    public void ccfExceptionMessageAndCause() {
        Throwable cause = new RuntimeException("root cause");
        CCFException e = new CCFException("wrapper", cause);
        assertEquals("wrapper", e.getMessage());
        assertEquals(cause, e.getCause());
    }

    @Test
    public void ccfRuntimeExceptionDefault() {
        CCFRuntimeException e = new CCFRuntimeException();
        assertNull(e.getMessage());
    }

    @Test
    public void ccfRuntimeExceptionMessage() {
        CCFRuntimeException e = new CCFRuntimeException("test message");
        assertEquals("test message", e.getMessage());
    }

    @Test
    public void ccfRuntimeExceptionCause() {
        Throwable cause = new RuntimeException("root cause");
        CCFRuntimeException e = new CCFRuntimeException(cause);
        assertEquals(cause, e.getCause());
    }

    @Test
    public void ccfRuntimeExceptionMessageAndCause() {
        Throwable cause = new RuntimeException("root cause");
        CCFRuntimeException e = new CCFRuntimeException("wrapper", cause);
        assertEquals("wrapper", e.getMessage());
        assertEquals(cause, e.getCause());
    }
}