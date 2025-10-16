package com.mht_learning.mht_learning.service;

import com.mht_learning.mht_learning.config.RabbitMQConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CassoQueueService {
    private final RabbitTemplate rabbitTemplate;

    public void pushToQueue(String payload) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.CASO_EXCHANGE,
                RabbitMQConfig.CASO_ROUTING_KEY,
                payload
        );
    }
}
