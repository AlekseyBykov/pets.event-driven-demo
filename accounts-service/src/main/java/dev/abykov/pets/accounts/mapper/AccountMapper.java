package dev.abykov.pets.accounts.mapper;

import dev.abykov.pets.accounts.model.AccountEntity;
import dev.abykov.pets.common.rabbitmq.dto.AccountMessage;
import dev.abykov.pets.accounts.dto.AccountRequest;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public AccountEntity toEntity(AccountRequest request) {
        return AccountEntity.builder()
                .username(request.getUsername())
                .build();
    }

    public AccountMessage toMessage(AccountEntity entity) {
        return new AccountMessage(entity.getUsername());
    }
}
