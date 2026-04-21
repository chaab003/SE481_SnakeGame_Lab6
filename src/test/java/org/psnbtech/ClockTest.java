package org.psnbtech;

import org.junit.Test;
import static org.junit.Assert.*;

public class ClockTest {

    @Test
    public void newClockIsNotPaused() {
        Clock clock = new Clock(10.0f);
        assertFalse(clock.isPaused());
    }
}