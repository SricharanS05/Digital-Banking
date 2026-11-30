package com.banking.digital_banking.controller;

import com.banking.digital_banking.dto.AccountRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @PostMapping
    public String createAccount(
            @RequestBody AccountRequest request) {

        return "Welcome " + request.getAccountHolder()
                + "! Your account creation request was received.";
    }

    @GetMapping("/{id}")
    public String getAccount(@PathVariable Long id) {

        return "Requested Account ID: " + id;
    }

    @GetMapping("/search")
    public String searchAccount(
        @RequestParam String name) {

       return "Searching account for: " + name;
    }
}