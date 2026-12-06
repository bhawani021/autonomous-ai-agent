package com.ai.agent;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ApplicationTest {

    @Test
    void shouldReturnApplicationName() {
        assertEquals(
                "Autonomous AI Agent",
                Application.getApplicationName()

        );
    }

    @Test
    void shouldReturnApplicationVersion() {
        assertEquals("1.0.0", Application.getVersion());
    }

    @Test
    void shouldStartApplicationSuccessfully() {
        assertDoesNotThrow(
                () -> Application.main(new String[0])
        );
    }
}
