package com.mq.rabbitmq.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${rabbit.queue.name}")
    private String queue;

    @Value("${rabbit.exchange.name}")
    private String exchange;

    // string bean for rabbitmq queue
    public Queue queue() {
        return new Queue(queue);
    }

    public TopicExchange exchange() {
        return new TopicExchange(exchange);
    }
}
