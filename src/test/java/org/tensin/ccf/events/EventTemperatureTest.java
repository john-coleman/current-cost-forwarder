package org.tensin.ccf.events;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class EventTemperatureTest {

    @Test
    public void constructorAndGetters() {
        EventTemperature event = new EventTemperature("  sensor1  ", "  id1  ", -5.5);

        assertEquals("sensor1", event.getSensor());
        assertEquals("id1", event.getId());
        assertEquals(-5.5, event.getTemperature(), 0.0001);
        assertTrue(event.getTimestamp() > 0);
    }

    @Test
    public void enhanceTopicWithInternalValues() {
        EventTemperature event = new EventTemperature("sensor1", "id1", 22.5);
        String result = event.enhanceTopicWithInternalValues("metrics/${sensor}/${id}");

        assertEquals("metrics/sensor1/id1", result);
    }

    @Test
    public void format() {
        EventTemperature event = new EventTemperature("sensor1", "id1", 22.5);
        assertEquals("22.5", event.format());
    }

    @Test
    public void equalsAndHashCode() {
        EventTemperature a = new EventTemperature("sensor1", "id1", 22.5);
        EventTemperature b = new EventTemperature("sensor1", "id1", 22.5);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void notEquals() {
        EventTemperature a = new EventTemperature("sensor1", "id1", 22.5);
        EventTemperature b = new EventTemperature("sensor2", "id1", 22.5);

        org.junit.Assert.assertNotEquals(a, b);
    }

    @Test
    public void setter() {
        EventTemperature event = new EventTemperature("sensor1", "id1", 22.5);

        event.setTemperature(30.0);

        assertEquals(30.0, event.getTemperature(), 0.0001);
        assertEquals("30.0", event.format());
    }

    @Test
    public void toStringContainsFields() {
        EventTemperature event = new EventTemperature("sensor1", "id1", 15.0);
        String str = event.toString();

        assertTrue(str.contains("sensor1") || str.contains("sensor"));
    }
}