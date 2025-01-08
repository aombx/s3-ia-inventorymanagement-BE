package nl.fontys.s3.s3iainventorymanagement.business;

import java.util.Map;

public interface LockService {

    Map<String, Object> lockItem(Long itemId, String user);

    Map<String, Object> unlockItem(Long itemId, String user);
}
