package dev.abykov.pets.message.repository;

import dev.abykov.pets.message.model.ReceivedAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReceivedAccountRepository extends JpaRepository<ReceivedAccountEntity, Long> {
}
