package dev.abykov.pets.message.listener;

import dev.abykov.pets.common.rabbitmq.config.RabbitMQConfig;
import dev.abykov.pets.common.rabbitmq.dto.AccountMessage;
import dev.abykov.pets.message.mapper.ReceivedAccountMapper;
import dev.abykov.pets.message.model.ReceivedAccountEntity;
import dev.abykov.pets.message.repository.ReceivedAccountRepository;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class MessageListener {

    private static final Logger LOG = LoggerFactory.getLogger(MessageListener.class);

    private final ReceivedAccountRepository repository;
    private final ReceivedAccountMapper mapper;

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void handleMessage(AccountMessage message) {
        LOG.info("Received message from RabbitMQ: {}", message.getUsername());

        ReceivedAccountEntity entity = mapper.toEntity(message);
        repository.save(entity);
    }
}
