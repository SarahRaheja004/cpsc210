package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class EventTest {
    private Event e;
    private Date d;
    private Event testEvent1;
    private Event testEvent2;

    //NOTE: these tests might fail if time at which line (2) below is executed
    //is different from time that line (1) is executed.  Lines (1) and (2) must
    //run in same millisecond for this test to make sense and pass.

    @BeforeEach
    public void runBefore() {
        e = new Event("Sensor open at door");   // (1)
        d = Calendar.getInstance().getTime();   // (2)
        testEvent1 = new Event("Event");
        testEvent2 = new Event("Event");
    }

    @Test
    public void testEvent() {
        assertEquals("Sensor open at door", e.getDescription());
        assertEquals(d, e.getDate());
    }

    @Test
    public void testToString() {
        assertEquals(d.toString() + "\n" + "Sensor open at door", e.toString());
    }

    @Test
    public void testEqualsOnSameObject() {
        assertTrue(testEvent1.equals(testEvent1));

    }

    @Test
    public void testEqualOnSameThing() {
        assertTrue(testEvent1.equals(testEvent2));
    }

    @Test
    public void testEqualsDifferentEvents() {
        Event event3 = new Event("Test Event 1");
        Event event4 = new Event("Test Event 2");
        assertFalse(event3.equals(event4));
    }

    @Test
    public void testEqualsIfNull() {

        assertFalse(testEvent1.equals(null));
    }

    @Test
    public void testHashCode() {
        assertEquals(testEvent1.hashCode(), testEvent1.hashCode());
    }

    @Test
    public void testHashCodeSameEvent() {
        assertEquals(testEvent1.hashCode(), testEvent2.hashCode());
    }

    @Test
    public void testHashCodeWhenEventNotSame() {
        Event event3 = new Event("Test Event 3");
        Event event4 = new Event("Test Event 4");
        assertNotEquals(event3.hashCode(), event4.hashCode());
    }

}
