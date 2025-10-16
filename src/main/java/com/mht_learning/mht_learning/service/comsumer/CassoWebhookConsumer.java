package com.mht_learning.mht_learning.service.comsumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mht_learning.mht_learning.config.RabbitMQConfig;
import com.mht_learning.mht_learning.dto.LinkResponse;
import com.mht_learning.mht_learning.service.GoogleDriveCopyService;
import com.mht_learning.mht_learning.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import vn.payos.model.webhooks.WebhookData;

@Service
@RequiredArgsConstructor
@Slf4j
public class CassoWebhookConsumer {

    private final GoogleDriveCopyService googleDriveCopyService;

  private final NotificationService notificationService;

  private final ObjectMapper objectMapper;

  @RabbitListener(queues = RabbitMQConfig.CASO_QUEUE)
  public void processWebhook(String payload) throws Exception {
      WebhookData request = objectMapper.readValue(payload, WebhookData.class);
      String uuid = request.getOrderCode().toString();
      log.info("UUID {}", uuid);
      notificationService.notifyTab(uuid, new LinkResponse("processing"));

      copySheetAsync(uuid);
  }

    @Async
    public void copySheetAsync(String uuid) {
        try {
            String link = googleDriveCopyService.copyGoogleSheet("");
            notificationService.notifyTab(uuid, new LinkResponse(link));
        } catch (Exception e) {
            log.error("Copy Google Sheet failed", e);
            notificationService.notifyTab(uuid, new LinkResponse("error"));
        }
    }
}
