package nl.fontys.s3.s3iainventorymanagement.business.impl;

import nl.fontys.s3.s3iainventorymanagement.business.LockService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class LockServiceImplTest {

    private LockService lockService;

    @BeforeEach
    void setUp() {
        lockService = new LockServiceImpl();
    }

    @Test
    void testLockItem_Success() {
        // Arrange
        Long itemId = 1L;
        String user = "user1";

        // Act
        Map<String, Object> response = lockService.lockItem(itemId, user);

        // Assert
        assertTrue((Boolean) response.get("success"));
        assertEquals("LOCK", response.get("action"));
        assertEquals(itemId, response.get("itemId"));
        assertEquals(user, response.get("user"));
    }

    @Test
    void testLockItem_RelockBySameUser() {
        // Arrange
        Long itemId = 1L;
        String user = "user1";

        // First lock
        lockService.lockItem(itemId, user);

        // Act
        Map<String, Object> response = lockService.lockItem(itemId, user);

        // Assert
        assertTrue((Boolean) response.get("success"));
        assertEquals("RELOCK", response.get("action"));
        assertEquals(itemId, response.get("itemId"));
        assertEquals(user, response.get("user"));
    }

    @Test
    void testLockItem_FailedByDifferentUser() {
        // Arrange
        Long itemId = 1L;
        String user1 = "user1";
        String user2 = "user2";

        // First lock by user1
        lockService.lockItem(itemId, user1);

        // Act
        Map<String, Object> response = lockService.lockItem(itemId, user2);

        // Assert
        assertFalse((Boolean) response.get("success"));
        assertEquals("FAILED", response.get("action"));
        assertEquals(itemId, response.get("itemId"));
        assertEquals(user1, response.get("currentOwner")); // Locked by user1
    }

    @Test
    void testUnlockItem_Success() {
        // Arrange
        Long itemId = 1L;
        String user = "user1";

        // Lock the item first
        lockService.lockItem(itemId, user);

        // Act
        Map<String, Object> response = lockService.unlockItem(itemId, user);

        // Assert
        assertTrue((Boolean) response.get("success"));
        assertEquals("UNLOCK", response.get("action"));
        assertEquals(itemId, response.get("itemId"));
    }

    @Test
    void testUnlockItem_FailedByDifferentUser() {
        // Arrange
        Long itemId = 1L;
        String user1 = "user1";
        String user2 = "user2";

        // Lock the item by user1
        lockService.lockItem(itemId, user1);

        // Act
        Map<String, Object> response = lockService.unlockItem(itemId, user2);

        // Assert
        assertFalse((Boolean) response.get("success"));
        assertEquals("Unlock failed. Item is locked by another user.", response.get("message"));
    }

    @Test
    void testUnlockItem_FailedWhenNotLocked() {
        // Arrange
        Long itemId = 1L;
        String user = "user1";

        // Act
        Map<String, Object> response = lockService.unlockItem(itemId, user);

        // Assert
        assertFalse((Boolean) response.get("success"));
    }
}
