package com.ejercicio.demo.controller;

import com.ejercicio.demo.model.Account;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody Account account){
            Account response = accountService.createAccount(account);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}
