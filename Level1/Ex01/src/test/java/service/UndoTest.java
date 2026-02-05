package service;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UndoTest {

    private Undo undo;

    @BeforeEach
    void sutUp() {
        undo = Undo.getInstance();
        while(undo.getHistorySize() > 0) {
            undo.undoCommand();
        }
    }

    @Test
    void testSingletonIdentity() {
        Undo instance1 = Undo.getInstance();
        Undo instance2 = Undo.getInstance();
        assertSame(instance1, instance2);
    }

    @Test
    void testAddCommandIncreasesSize() {
        undo.addCommand("git init");
        undo.addCommand("git add .");
        assertEquals(2, undo.getHistorySize());
    }

    @Test
    void testUndoCommandDeletesLastCommand() {
        undo.addCommand("git init");
        undo.addCommand("git add .");
        String lastCommand = undo.undoCommand();
        assertEquals("git add .", lastCommand);
        assertEquals(1, undo.getHistorySize());

    }
    @Test
    void testUndoWhenEmptyReturnsNull() {
        assertNull(undo.undoCommand());
    }

    @Test
    void testShowHistoryDoesNotCrash() {
        assertDoesNotThrow(() -> undo.showHistory());
    }



}
