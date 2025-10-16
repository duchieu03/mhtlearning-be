package com.mht_learning.mht_learning.dto;

import lombok.Data;

@Data
public class CallbackRequest {
    private String code;
    private WebhookRequest data;
}
