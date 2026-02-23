package tr.com.sisbank.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.context.SecurityContextHolder;
import tr.com.sisbank.model.BankAccount;
import tr.com.sisbank.model.Customer;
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

    @PostMapping("/customers")
    public Customer addCustomer(@RequestParam String username, @RequestParam String email, 
                              @RequestParam String first, @RequestParam String last) {
        return bankService.createCustomer(username, email, first, last);
    }

    @PostMapping("/accounts")
    public BankAccount addAccount(@RequestParam Long customerId, @RequestParam String accountNo, 
                                @RequestParam BigDecimal balance) {
        return bankService.createAccount(customerId, accountNo, balance);
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam String accountNo, @RequestParam BigDecimal amount) {
        bankService.depositMoney(accountNo, amount);
        return "Para yatırma başarılı!";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam String accountNo, @RequestParam BigDecimal amount) {
        bankService.withdrawMoney(accountNo, amount);
        return "Para çekme başarılı!";
    }

    @GetMapping("/accounts")
    public List<BankAccount> getAllAccounts() {
        return accountRepository.findAll();
    }

    @GetMapping("/my-accounts")
    public List<BankAccount> getMyAccounts() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return bankService.getAccountsByUsername(username);
    }
}
