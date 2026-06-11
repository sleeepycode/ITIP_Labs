package org.example.service;
import org.slf4j.Logger; import org.slf4j.LoggerFactory; import org.springframework.stereotype.Service;
@Service
public class TelegramService implements AdvancedMessageService {
    private static final Logger log = LoggerFactory.getLogger(TelegramService.class);
    public void sendMessage(String message, String recipient) { log.info("Telegram -> {}: {}", recipient, message); }
    public String getChannelName() { return "Telegram"; }
}
