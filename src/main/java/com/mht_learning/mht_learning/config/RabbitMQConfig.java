package com.mht_learning.mht_learning.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String CASO_QUEUE = "casso-queue";
    public static final String CASO_EXCHANGE = "casso-exchange";
    public static final String CASO_ROUTING_KEY = "casso-routing-key";

    @Bean
    Queue cassoQueue() {
        return new Queue(CASO_QUEUE, true);
    }

    @Bean
    DirectExchange cassoExchange() {
        return new DirectExchange(CASO_EXCHANGE);
    }

    @Bean
    Binding cassoBinding(Queue cassoQueue, DirectExchange cassoExchange) {
        return BindingBuilder.bind(cassoQueue).to(cassoExchange).with(CASO_ROUTING_KEY);
    }
}