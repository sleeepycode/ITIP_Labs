package org.example.service;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificationManager {
    private final List<MessageService> services;
    public NotificationManager(List<MessageService> services) { this.services = services; }
    public void notify(String message, String recipient) { services.forEach(service -> service.sendMessage(message, recipient)); }
    public int serviceCount() { return services.size(); }
}
