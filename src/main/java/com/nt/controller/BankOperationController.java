package com.nt.controller;

import java.util.Map;
import java.util.Random;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BankOperationController {

    @GetMapping("/")
    public String showHome() {
        return "home";
    }

    @GetMapping("/offer")
    public String showOffer() {
        return "offers";
    }

    @GetMapping("/balance")
    @PreAuthorize("hasAnyAuthority('CUSTOMER','MANAGER')")
    public String checkBalance() {
        return "show_balance";
    }

    @GetMapping("/approve")
    @PreAuthorize("hasAuthority('MANAGER')")
    public String approveLoan(Map<String, Object> map) {
        map.put("amount", new Random().nextInt(10_000_000));
        return "loan_approve";
    }

    @GetMapping("/denied")
    public String accessDenied() {
        return "access_denied";
    }
}
