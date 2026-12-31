package org.tensin.ccf.model.message;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Collection;

import org.junit.Test;

public class CurrentCostMessageTest {

    @Test
    public void gettersAndSetters() {
        CurrentCostMessage msg = new CurrentCostMessage();

        msg.setSensor("sensor-123");
        msg.setId("id-456");
        msg.setTemperature(22.5);
        msg.setType(1);

        Collection<AbstractCurrentCostChannel> channels = new ArrayList<AbstractCurrentCostChannel>();
        CurrentCostChannelCH1 ch1 = new CurrentCostChannelCH1();
        ch1.setWatts(100);
        channels.add(ch1);
        msg.setChannels(channels);

        assertEquals("sensor-123", msg.getSensor());
        assertEquals("id-456", msg.getId());
        assertEquals(22.5, msg.getTemperature(), 0.0001);
        assertEquals(1, msg.getType());
        assertEquals(1, msg.getChannels().size());
        assertEquals(100, msg.getChannels().iterator().next().getWatts());
    }

    @Test
    public void allChannelTypes() {
        CurrentCostMessage msg = new CurrentCostMessage();
        Collection<AbstractCurrentCostChannel> channels = new ArrayList<AbstractCurrentCostChannel>();

        for (int i = 1; i <= 9; i++) {
            AbstractCurrentCostChannel ch;
            switch (i) {
            case 1:
                ch = new CurrentCostChannelCH1();
                break;
            case 2:
                ch = new CurrentCostChannelCH2();
                break;
            case 3:
                ch = new CurrentCostChannelCH3();
                break;
            case 4:
                ch = new CurrentCostChannelCH4();
                break;
            case 5:
                ch = new CurrentCostChannelCH5();
                break;
            case 6:
                ch = new CurrentCostChannelCH6();
                break;
            case 7:
                ch = new CurrentCostChannelCH7();
                break;
            case 8:
                ch = new CurrentCostChannelCH8();
                break;
            default:
                ch = new CurrentCostChannelCH9();
                break;
            }
            ch.setWatts(i * 10);
            channels.add(ch);
        }

        msg.setChannels(channels);

        assertEquals(9, msg.getChannels().size());
        int idx = 1;
        for (AbstractCurrentCostChannel ch : msg.getChannels()) {
            assertEquals(idx * 10, ch.getWatts());
            idx++;
        }
    }

    @Test
    public void toStringNotNull() {
        CurrentCostMessage msg = new CurrentCostMessage();
        msg.setSensor("test");
        assertNotNull(msg.toString());
    }

    @Test
    public void equalsAndHashCode() {
        CurrentCostMessage a = new CurrentCostMessage();
        a.setSensor("sensor1");
        a.setId("id1");

        CurrentCostMessage b = new CurrentCostMessage();
        b.setSensor("sensor1");
        b.setId("id1");

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void notEquals() {
        CurrentCostMessage a = new CurrentCostMessage();
        a.setSensor("sensor1");

        CurrentCostMessage b = new CurrentCostMessage();
        b.setSensor("sensor2");

        org.junit.Assert.assertNotEquals(a, b);
    }
}