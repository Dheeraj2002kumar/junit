package org.example;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("SessionManager Lifecycle Tests")
class SessionManagerTest {

    private static SessionManager session;

    @BeforeAll
    static void initDatabaseConnection() {
        // Runs ONCE before any test method in this class executes (must be static by default)
        System.out.println("1. [@BeforeAll] Opening shared SessionManager connection...");
        session = new SessionManager();
        session.connect();
    }

    @BeforeEach
    void prepareTestState() {
        // Runs BEFORE EACH @Test method
        System.out.println("  2. [@BeforeEach] Inserting default startup log...");
        session.addLog("INIT_LOG");
    }

    @Test
    @DisplayName("Test 1: Adding a user login log increases log count to 2")
    void testAddLoginLog() {
        System.out.println("    -> Running Test 1: testAddLoginLog");
        session.addLog("USER_LOGIN");
        assertEquals(2, session.getLogs().size(),
                "FAILED: Expected 2 logs (INIT_LOG + USER_LOGIN)");
    }

    @Test
    @DisplayName("Test 2: Adding an error log starts clean without Test 1's data")
    void testAddErrorLog() {
        System.out.println("    -> Running Test 2: testAddErrorLog");
        session.addLog("ERROR_404");
        assertEquals(2, session.getLogs().size(),
                "FAILED: Expected 2 logs (INIT_LOG + ERROR_404)");
        assertFalse(session.getLogs().contains("USER_LOGIN"),
                "FAILED: Data from Test 1 leaked into Test 2");
    }

    @AfterEach
    void resetTestState() {
        // Runs AFTER EACH @Test method to guarantee clean isolation
        System.out.println("  3. [@AfterEach] Clearing logs after test...");
        session.clearLogs();
    }

    @AfterAll
    static void closeDatabaseConnection() {
        // Runs ONCE after all tests in this class have finished (must be static by default)
        System.out.println("4. [@AfterAll] Closing shared SessionManager connection...");
        session.disconnect();
        assertFalse(session.isConnected());
    }
}
