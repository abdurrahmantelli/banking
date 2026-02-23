package tr.com.sisbank.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tr.com.sisbank.model.BankAccount;
import tr.com.sisbank.repository.BankAccountRepository;
import tr.com.sisbank.service.BankService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/bank")
@RequiredArgsConstructor
public class BankTestController {

    private final BankService bankService;
    private final BankAccountRepository accountRepository;

    @PostMapping("/transfer")
    public String transfer(@RequestParam String from, @RequestParam String to, @RequestParam BigDecimal amount) {
        bankService.transferMoney(from, to, amount);
        return "Transfer Başarılı!";
    }

    @GetMapping("/accounts")
    public List<BankAccount> getAllAccounts() {
        return accountRepository.findAll();
    }
}
