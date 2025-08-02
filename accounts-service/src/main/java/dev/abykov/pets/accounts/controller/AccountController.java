package dev.abykov.pets.accounts.controller;

import dev.abykov.pets.accounts.service.AccountService;
import dev.abykov.pets.accounts.dto.AccountRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService service;

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody AccountRequest request) {
        service.create(request);

        return ResponseEntity.ok().build();
    }
}
