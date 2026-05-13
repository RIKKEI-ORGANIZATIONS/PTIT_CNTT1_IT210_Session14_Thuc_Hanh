package org.example.banking.controller;

import org.example.banking.service.BankingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BankController {

    private final BankingService bankingService;

    public BankController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @GetMapping("/accounts")
    public String accounts(Model model) {

        model.addAttribute(
                "accounts",
                bankingService.getAllAccounts()
        );

        return "accounts";
    }

    @GetMapping("/transfer")
    public String transferPage() {
        return "transfer";
    }

    @PostMapping("/transfer")
    public String transferMoney(
            @RequestParam Long fromId,
            @RequestParam Long toId,
            @RequestParam double amount
    ) {

        bankingService.transferMoney(
                fromId,
                toId,
                amount
        );

        return "redirect:/accounts";
    }

    @GetMapping("/logs")
    public String logs(Model model) {

        model.addAttribute(
                "logs",
                bankingService.getAllLogs()
        );

        return "logs";
    }
}