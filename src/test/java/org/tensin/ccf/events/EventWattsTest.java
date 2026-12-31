package org.tensin.ccf.events;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class EventWattsTest {

    @Test
    public void constructorAndGetters() {
        EventWatts event = new EventWatts("  sensor1  ", "  id1  ", "  ch1  ", 1234);

        assertEquals("sensor1", event.getSensor());
        assertEquals("id1", event.getId());
        assertEquals("ch1", event.getChannel());
        assertEquals(1234, event.getWatts());
        assertTrue(event.getTimestamp() > 0);
    }

    @Test
    public void enhanceTopicWithInternalValues() {
        EventWatts event = new EventWatts("sensor1", "id1", "ch1", 500);
        String result = event.enhanceTopicWithInternalValues("metrics/${sensor}/${id}/${channel}");

        assertEquals("metrics/sensor1/id1/ch1", result);
    }

    @Test
    public void format() {
        EventWatts event = new EventWatts("sensor1", "id1", "ch1", 987);
        assertEquals("987", event.format());
    }

    @Test
    public void equalsAndHashCode() {
        EventWatts a = new EventWatts("sensor1", "id1", "ch1", 500);
        EventWatts b = new EventWatts("sensor1", "id1", "ch1", 500);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void notEquals() {
        EventWatts a = new EventWatts("sensor1", "id1", "ch1", 500);
        EventWatts b = new EventWatts("sensor2", "id1", "ch1", 500);

        org.junit.Assert.assertNotEquals(a, b);
    }

    @Test
    public void setters() {
        EventWatts event = new EventWatts("sensor1", "id1", "ch1", 100);

        event.setChannel("ch2");
        event.setWatts(200);

        assertEquals("ch2", event.getChannel());
        assertEquals(200, event.getWatts());
        assertEquals("200", event.format());
    }

    @Test
    public void toStringContainsFields() {
        EventWatts event = new EventWatts("sensor1", "id1", "ch1", 300);
        String str = event.toString();

        assertTrue(str.contains("sensor1") || str.contains("sensor"));
    }
}