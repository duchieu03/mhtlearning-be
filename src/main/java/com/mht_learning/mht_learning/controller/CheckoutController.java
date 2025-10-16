package com.mht_learning.mht_learning.controller;

import com.mht_learning.mht_learning.dto.CreatePaymentLinkRequestBody;
import com.mht_learning.mht_learning.type.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import vn.payos.PayOS;
import vn.payos.model.v2.paymentRequests.CreatePaymentLinkRequest;
import vn.payos.model.v2.paymentRequests.CreatePaymentLinkResponse;
import vn.payos.model.v2.paymentRequests.PaymentLinkItem;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
@Slf4j
public class CheckoutController {

    private final PayOS payOS;

    @PostMapping(path = "/create")
    public ApiResponse<CreatePaymentLinkResponse> createPaymentLink(
            @RequestBody CreatePaymentLinkRequestBody request) {
        try {
            final String productName = request.getProductName();
            final String description = request.getDescription();
            final String returnUrl = request.getReturnUrl();
            final String cancelUrl = request.getCancelUrl();
            final long price = request.getPrice();
            long orderCode = request.getOrderCode();
            PaymentLinkItem item =
                    PaymentLinkItem.builder().name(productName).quantity(1).price(price).build();

            CreatePaymentLinkRequest paymentData =
                    CreatePaymentLinkRequest.builder()
                            .orderCode(orderCode)
                            .description(description)
                            .amount(price)
                            .item(item)
                            .returnUrl(returnUrl)
                            .cancelUrl(cancelUrl)
                            .build();

            CreatePaymentLinkResponse data = payOS.paymentRequests().create(paymentData);
            return ApiResponse.success(data);
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Create Order {} Fail", request.getOrderCode());
            return ApiResponse.error("fail");
        }
    }

    @GetMapping("/success")
    public String success(){
        return "success";
    }

    @GetMapping("/cancel")
    public String error(){
        return "error";
    }
}
