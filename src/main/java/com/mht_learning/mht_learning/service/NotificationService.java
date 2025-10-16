package com.mht_learning.mht_learning.service;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

  private final SimpMessagingTemplate messagingTemplate;

  public NotificationService(SimpMessagingTemplate messagingTemplate) {
    this.messagingTemplate = messagingTemplate;
  }

  public void notifyTab(String id, Object payload) {
    messagingTemplate.convertAndSend("/user/queue/payment-status/" + id, payload);
  }
}

