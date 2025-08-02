package dev.abykov.pets.accounts.service;

import dev.abykov.pets.accounts.mapper.AccountMapper;
import dev.abykov.pets.accounts.model.AccountEntity;
import dev.abykov.pets.accounts.repository.AccountRepository;
import dev.abykov.pets.common.rabbitmq.config.RabbitMQConfig;
import dev.abykov.pets.common.rabbitmq.dto.AccountMessage;
import dev.abykov.pets.accounts.dto.AccountRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository repository;
    private final RabbitTemplate rabbitTemplate;
    private final AccountMapper mapper;

    public void create(AccountRequest request) {
        AccountEntity entity = repository.save(
                mapper.toEntity(request)
        );

        AccountMessage message = mapper.toMessage(entity);
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                RabbitMQConfig.ROUTING_KEY,
                message
        );
    }
}
