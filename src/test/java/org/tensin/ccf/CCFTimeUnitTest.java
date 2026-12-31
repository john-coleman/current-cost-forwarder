package org.tensin.ccf;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.util.concurrent.TimeUnit;

import org.junit.Test;

public class CCFTimeUnitTest {

    @Test
    public void parseSeconds() {
        CCFTimeUnit unit = CCFTimeUnit.parseTime("10s");
        assertEquals(10, unit.toSeconds());
        assertEquals(TimeUnit.MILLISECONDS, unit.getTimeUnit());
    }

    @Test
    public void parseMinutes() {
        CCFTimeUnit unit = CCFTimeUnit.parseTime("5m");
        assertEquals(5, unit.toMinutes());
    }

    @Test
    public void parseHours() {
        CCFTimeUnit unit = CCFTimeUnit.parseTime("2h");
        assertEquals(7200000L, unit.toMilliseconds());
    }

    @Test
    public void parseDays() {
        CCFTimeUnit unit = CCFTimeUnit.parseTime("1d");
        assertEquals(86400000L, unit.toMilliseconds());
    }

    @Test
    public void parseWeeks() {
        CCFTimeUnit unit = CCFTimeUnit.parseTime("1w");
        assertEquals(604800000L, unit.toMilliseconds());
    }

    @Test
    public void parseCapitalS() {
        CCFTimeUnit unit = CCFTimeUnit.parseTime("1000S");
        assertEquals(1000L, unit.toMilliseconds());
    }

    @Test
    public void parseRawMilliseconds() {
        CCFTimeUnit unit = CCFTimeUnit.parseTime("500");
        assertEquals(500L, unit.toMilliseconds());
    }

    @Test(expected = CCFRuntimeException.class)
    public void parseTimeInvalidThrows() {
        CCFTimeUnit.parseTime("abc");
    }

    @Test
    public void parseTimeWithDefault() {
        CCFTimeUnit defaultUnit = new CCFTimeUnit(100, TimeUnit.MILLISECONDS);
        CCFTimeUnit result = CCFTimeUnit.parseTime(null, defaultUnit);
        assertEquals(defaultUnit, result);

        result = CCFTimeUnit.parseTime("", defaultUnit);
        assertEquals(defaultUnit, result);
    }

    @Test
    public void parseTimeWithDefaultString() {
        CCFTimeUnit result = CCFTimeUnit.parseTime(null, "5s");
        assertEquals(5, result.toSeconds());
    }

    @Test
    public void format() {
        CCFTimeUnit unit = new CCFTimeUnit(3723000, TimeUnit.MILLISECONDS);
        String formatted = unit.format();
        assertNotNull(formatted);
        assertEquals("1h 2m 3s", formatted);
    }

    @Test
    public void toStringVariants() {
        assertEquals("100ms", new CCFTimeUnit(100, TimeUnit.MILLISECONDS).toString());
        assertEquals("10s", new CCFTimeUnit(10, TimeUnit.SECONDS).toString());
        assertEquals("5m", new CCFTimeUnit(5, TimeUnit.MINUTES).toString());
        assertEquals("1h", new CCFTimeUnit(1, TimeUnit.HOURS).toString());
        assertEquals("1d", new CCFTimeUnit(1, TimeUnit.DAYS).toString());
        assertEquals("1000ns", new CCFTimeUnit(1000, TimeUnit.NANOSECONDS).toString());
        assertEquals("1000us", new CCFTimeUnit(1000, TimeUnit.MICROSECONDS).toString());
    }

    @Test
    public void equalsAndHashCode() {
        CCFTimeUnit a = new CCFTimeUnit(100, TimeUnit.SECONDS);
        CCFTimeUnit b = new CCFTimeUnit(100, TimeUnit.SECONDS);
        CCFTimeUnit c = new CCFTimeUnit(200, TimeUnit.SECONDS);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        org.junit.Assert.assertNotEquals(a, c);
    }

    @Test
    public void gettersAndSetters() {
        CCFTimeUnit unit = new CCFTimeUnit();
        unit.setDuration(42);
        unit.setTimeUnit(TimeUnit.SECONDS);

        assertEquals(42, unit.getDuration());
        assertEquals(TimeUnit.SECONDS, unit.getTimeUnit());
        assertEquals(42, unit.toSeconds());
        assertEquals(42000, unit.toMilliseconds());
    }
}