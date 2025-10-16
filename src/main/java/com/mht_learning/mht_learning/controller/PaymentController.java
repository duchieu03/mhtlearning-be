package com.mht_learning.mht_learning.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mht_learning.mht_learning.dto.WebhookRequest;
import com.mht_learning.mht_learning.service.CassoQueueService;
import com.mht_learning.mht_learning.service.GoogleDriveCopyService;
import com.mht_learning.mht_learning.type.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import vn.payos.PayOS;
import vn.payos.model.webhooks.WebhookData;

@RestController
@RequestMapping("/payment")
@RequiredArgsConstructor
@Slf4j
public class PaymentController
{
    private final PayOS payOS;

    private final CassoQueueService queueService;

    private final GoogleDriveCopyService googleDriveCopyService;

    private final ObjectMapper objectMapper;

    @PostMapping(path = "/webhook")
    public ApiResponse<WebhookData> payosTransferHandler(@RequestBody Object request)
            throws JsonProcessingException, IllegalArgumentException {
        try {
            WebhookData data = payOS.webhooks().verify(request);
            log.info("Received request: {}", request);
            queueService.pushToQueue(objectMapper.writeValueAsString(data));
            return ApiResponse.success(data, "Webhook delivered");
        } catch (Exception e) {
            e.printStackTrace();
            return ApiResponse.error(e.getMessage());
        }
    }

    @GetMapping
    public ApiResponse<String> copyFile(@RequestParam String pathFile) throws Exception {
        return ApiResponse.success(googleDriveCopyService.copyGoogleSheet(pathFile));
    }
}
