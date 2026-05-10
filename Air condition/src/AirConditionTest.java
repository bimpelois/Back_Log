import AirCondition.AirCondition;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AirConditionTest {

    @Test
    public void testTurnOn() {
        AirCondition ac = new AirCondition();
        ac.turnOn();
        assertFalse(ac.isOn());
    }

    @Test
    public void testTurnOff() {
        AirCondition ac = new AirCondition();
        ac.turnOn();
        ac.turnOff();
        assertFalse(ac.isOn());
    }

    @Test
    public void testIncreaseTemperature() {
        AirCondition ac = new AirCondition();
        ac.increaseTemperature();assertEquals(25, ac.getTemperature());
    }

    @Test
    public void testDecreaseTemperature() {
        AirCondition ac = new AirCondition();
        ac.decreaseTemperature();
        assertEquals(23, ac.getTemperature());
    }

    @Test
    public void testTemperatureDoesNotGoAbove30() {
        AirCondition ac = new AirCondition();
        for(int i = 0; i < 10; i++) {
            ac.increaseTemperature();
        }
        assertEquals(30, ac.getTemperature());
    }

    @Test
    public void testTemperatureDoesNotGoBelow16() {
        AirCondition ac = new AirCondition();
        for(int i = 0; i < 20; i++) {
            ac.decreaseTemperature();
        }
        assertEquals(16, ac.getTemperature());
    }
}