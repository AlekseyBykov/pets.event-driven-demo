package dev.abykov.pets.message.mapper;

import dev.abykov.pets.common.rabbitmq.dto.AccountMessage;
import dev.abykov.pets.message.model.ReceivedAccountEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ReceivedAccountMapper {

    public ReceivedAccountEntity toEntity(AccountMessage message) {
        return ReceivedAccountEntity.builder()
                .username(message.getUsername())
                .receivedAt(LocalDateTime.now())
                .build();
    }
}
