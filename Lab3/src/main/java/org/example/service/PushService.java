package org.example.service;
import org.slf4j.Logger; import org.slf4j.LoggerFactory; import org.springframework.stereotype.Service;
@Service
public class PushService implements AdvancedMessageService {
    private static final Logger log = LoggerFactory.getLogger(PushService.class);
    public void sendMessage(String message, String recipient) { log.info("Push -> {}: {}", recipient, message); }
    public String getChannelName() { return "Push"; }
}
