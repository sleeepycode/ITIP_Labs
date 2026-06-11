package org.example.service;
import org.slf4j.Logger; import org.slf4j.LoggerFactory; import org.springframework.stereotype.Service;
@Service
public class SmsService implements AdvancedMessageService {
    private static final Logger log = LoggerFactory.getLogger(SmsService.class);
    public void sendMessage(String message, String recipient) { log.info("SMS -> {}: {}", recipient, message); }
    public String getChannelName() { return "SMS"; }
}
