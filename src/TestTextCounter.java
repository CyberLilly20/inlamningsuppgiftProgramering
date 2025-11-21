import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class TestTextCounter {
    @Test
    public void testRäkningAvRaderOchTecken() {
        TextCounter tCount = new TextCounter();
        tCount.läggTillRad("Liljanas inlämningsuppgift");

        assertEquals(1, tCount.getAntalRader());
        assertEquals(26, tCount.getAntalTecken());
    }

    @Test
    public void testOrdOchLängstaOrd() {
        TextCounter tCount = new TextCounter();
        tCount.läggTillRad("Introduktion till programmering");

        assertEquals(3, tCount.getAntalOrd());
        assertEquals("programmering", tCount.getLängstaOrd());
    }


    @Test
    public void testStopKontroll() {
        TextCounter stats = new TextCounter();
        stats.läggTillRad("stop");
        assertTrue(stats.ärStop());
        assertEquals(0, stats.getAntalRader());
    }
}
