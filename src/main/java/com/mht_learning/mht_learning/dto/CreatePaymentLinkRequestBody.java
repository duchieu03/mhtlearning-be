package com.mht_learning.mht_learning.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreatePaymentLinkRequestBody {
    private Long orderCode;
    private String productName;
    private String description;
    private String returnUrl;
    private int price;
    private String cancelUrl;
}
