package dev.abykov.pets.accounts.repository;

import dev.abykov.pets.accounts.model.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<AccountEntity, Long> {
}
