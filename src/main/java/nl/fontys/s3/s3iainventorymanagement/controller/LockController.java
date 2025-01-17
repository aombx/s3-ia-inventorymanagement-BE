package nl.fontys.s3.s3iainventorymanagement.controller;

import lombok.AllArgsConstructor;
import nl.fontys.s3.s3iainventorymanagement.business.LockService;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.LockRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.util.Map;

@AllArgsConstructor
@Controller
public class LockController {

    private static final Logger logger = LoggerFactory.getLogger(LockController.class);
    private final LockService lockServiceImpl;

    @MessageMapping("/lock")
    @SendTo("/topic/locks")
    public Map<String, Object> lockItem(LockRequest request) {

        Map<String, Object> lockResponse = lockServiceImpl.lockItem(request.getItemId(), request.getUser());
        return lockResponse;
    }

    @MessageMapping("/unlock")
    @SendTo("/topic/locks")
    public Map<String, Object> unlockItem(LockRequest request) {
        logger.info("Attempting to unlock item {} by user {}", request.getItemId(), request.getUser());
        Map<String, Object> unlockResponse = lockServiceImpl.unlockItem(request.getItemId(), request.getUser());
        logger.info("Unlock response for item {}: {}", request.getItemId(), unlockResponse);
        return unlockResponse;
    }
}
