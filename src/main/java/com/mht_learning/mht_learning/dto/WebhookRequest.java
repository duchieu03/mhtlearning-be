package com.mht_learning.mht_learning.dto;

import lombok.Data;

@Data
public class WebhookRequest {
  private String orderCode;
  private Long amount;
  private String description;
  private String accountNumber;
  private String reference;
  private String transactionDateTime;
  private String currency;
  private String paymentLinkId;
  private String code;
  private String desc;
  private String counterAccountBankId;
  private String counterAccountBankName;
  private String counterAccountNumber;
  private String virtualAccountName;
  private String virtualAccountNumber;
}
