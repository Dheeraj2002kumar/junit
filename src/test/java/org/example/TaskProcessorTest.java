package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("TaskProcessor Timeout Unit Tests")
class TaskProcessorTest {

    private final TaskProcessor processor = new TaskProcessor();

    @Test
    @DisplayName("Test 1: Fast task completes within 500ms limit (PASSES)")
    void testFastTaskWithinTimeout() {
        String result = assertTimeout(
                Duration.ofMillis(500),
                () -> processor.processFastTask(),
                "FAILED: Fast task exceeded the 500ms timeout"
        );
        assertEquals("Fast task completed", result);
    }

    @Test
    @DisplayName("Test 2: Slow task exceeds 500ms limit using assertTimeout (FAILS after waiting)")
    void testSlowTaskExceedsTimeout() {
        // Note: This test is designed to FAIL to demonstrate timeout detection.
        // assertTimeout waits for the full 2000ms before reporting how much it went over.
        assertTimeout(
                Duration.ofMillis(500),
                () -> processor.processSlowTask(),
                "FAILED: Slow task took longer than 500ms"
        );
    }

    @Test
    @DisplayName("Test 3: Hung task aborted immediately using assertTimeoutPreemptively (FAILS at 300ms)")
    void testInfiniteTaskAbortedPreemptively() {
        // Note: This test is designed to FAIL immediately at 300ms without freezing your test suite.
        assertTimeoutPreemptively(
                Duration.ofMillis(300),
                () -> processor.runInfiniteTask(),
                "FAILED: Infinite task was aborted after exceeding 300ms"
        );
    }

    @Test
    @Timeout(value = 1, unit = TimeUnit.SECONDS)
    @DisplayName("Test 4: Entire test method constrained to 1 second via @Timeout (PASSES)")
    void testMethodLevelTimeout() throws InterruptedException {
        String result = processor.processFastTask();
        assertEquals("Fast task completed", result);
    }
}
