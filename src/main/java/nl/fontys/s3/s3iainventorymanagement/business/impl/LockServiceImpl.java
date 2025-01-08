package nl.fontys.s3.s3iainventorymanagement.business.impl;

import nl.fontys.s3.s3iainventorymanagement.business.LockService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class LockServiceImpl implements LockService {

    private final Map<Long, String> lockMap = new ConcurrentHashMap<>();

    // Define constants for repeated string literals
    private static final String SUCCESS = "success";
    private static final String ACTION = "action";
    private static final String ITEM_ID = "itemId";
    private static final String USER = "user";
    private static final String CURRENT_OWNER = "currentOwner";
    private static final String MESSAGE = "message";

    @Override
    public synchronized Map<String, Object> lockItem(Long itemId, String user) {
        Map<String, Object> response = new HashMap<>();
        String currentOwner = lockMap.get(itemId);

        if (currentOwner == null) {
            lockMap.put(itemId, user);
            response.put(SUCCESS, true);
            response.put(ACTION, "LOCK");
            response.put(ITEM_ID, itemId);
            response.put(USER, user);
        } else if (currentOwner.equals(user)) {
            response.put(SUCCESS, true);
            response.put(ACTION, "RELOCK");
            response.put(ITEM_ID, itemId);
            response.put(USER, user);
        } else {
            response.put(SUCCESS, false);
            response.put(ACTION, "FAILED");
            response.put(ITEM_ID, itemId);
            response.put(CURRENT_OWNER, currentOwner);
        }

        return response;
    }

    @Override
    public synchronized Map<String, Object> unlockItem(Long itemId, String user) {
        Map<String, Object> response = new HashMap<>();
        String currentOwner = lockMap.get(itemId);

        if (user.equals(currentOwner)) {
            lockMap.remove(itemId);
            response.put(SUCCESS, true);
            response.put(ACTION, "UNLOCK");
            response.put(ITEM_ID, itemId);
        } else {
            response.put(SUCCESS, false);
            response.put(MESSAGE, "Unlock failed. Item is locked by another user.");
        }

        return response;
    }
}
