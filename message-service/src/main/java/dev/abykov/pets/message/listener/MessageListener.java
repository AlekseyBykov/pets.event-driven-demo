package dev.abykov.pets.message.listener;

import dev.abykov.pets.common.rabbitmq.dto.AccountMessage;
import dev.abykov.pets.common.rabbitmq.config.RabbitMQConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageListener {

    private static final Logger LOG = LoggerFactory.getLogger(MessageListener.class);

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void handleMessage(AccountMessage message) {
        LOG.info("Received message from RabbitMQ: {}", message.getUsername());
    }
}
