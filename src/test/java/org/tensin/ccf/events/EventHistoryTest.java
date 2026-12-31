package org.tensin.ccf.events;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.tensin.ccf.model.history.CurrentCostHistoryItemType;

public class EventHistoryTest {

    @Test
    public void constructorAndGetters() {
        EventHistory event = new EventHistory("  sensor1  ", CurrentCostHistoryItemType.DAY, "  12345  ", "  456  ");

        assertEquals("sensor1", event.getSensor());
        assertEquals("12345", event.getSeed());
        assertEquals("456", event.format());
        assertTrue(event.getTimestamp() > 0);
    }

    @Test
    public void enhanceTopicWithSeedAndType() {
        EventHistory event = new EventHistory("sensor1", CurrentCostHistoryItemType.HOUR, "seed1", "100");
        String result = event.enhanceTopicWithInternalValues("metrics/${sensor}/${seed}/${type}");

        assertEquals("metrics/sensor1/seed1/hourly", result);
    }

    @Test
    public void enhanceTopicWithAppendedType() {
        EventHistory event = new EventHistory("sensor1", CurrentCostHistoryItemType.MONTH, "seed1", "200");
        String result = event.enhanceTopicWithInternalValues("metrics/sensor1/seed1");

        assertEquals("metrics/sensor1/seed1/monthly", result);
    }

    @Test
    public void format() {
        EventHistory event = new EventHistory("sensor1", CurrentCostHistoryItemType.DAY, "seed1", "123.45");
        assertEquals("123.45", event.format());
    }

    @Test
    public void equalsAndHashCode() {
        EventHistory a = new EventHistory("sensor1", CurrentCostHistoryItemType.DAY, "seed1", "100");
        EventHistory b = new EventHistory("sensor1", CurrentCostHistoryItemType.DAY, "seed1", "100");

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void notEquals() {
        EventHistory a = new EventHistory("sensor1", CurrentCostHistoryItemType.DAY, "seed1", "100");
        EventHistory b = new EventHistory("sensor2", CurrentCostHistoryItemType.DAY, "seed1", "100");

        org.junit.Assert.assertNotEquals(a, b);
    }

    @Test
    public void toStringContainsFields() {
        EventHistory event = new EventHistory("sensor1", CurrentCostHistoryItemType.HOUR, "seed1", "42");
        String str = event.toString();

        assertTrue(str.contains("sensor1") || str.contains("SENSOR1") || str.contains("sensor"));
    }
}