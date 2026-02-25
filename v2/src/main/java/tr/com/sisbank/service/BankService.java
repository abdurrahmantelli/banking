package tr.com.sisbank.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tr.com.sisbank.model.BankAccount;
import tr.com.sisbank.model.Transaction;
import tr.com.sisbank.model.Customer;
import tr.com.sisbank.repository.BankAccountRepository;
import tr.com.sisbank.repository.CustomerRepository;
import tr.com.sisbank.repository.TransactionRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BankService {

    private final BankAccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final org.springframework.data.redis.core.RedisTemplate<String, Object> redisTemplate;

    private static final String ACCOUNT_CACHE_PREFIX = "account:";

    @Transactional
    public void transferMoney(String senderAccountNo, String receiverAccountNo, BigDecimal amount) {
        BankAccount sender = accountRepository.findByAccountNumber(senderAccountNo)
                .orElseThrow(() -> new RuntimeException("Gönderen hesap bulunamadı: " + senderAccountNo));
        
        BankAccount receiver = accountRepository.findByAccountNumber(receiverAccountNo)
                .orElseThrow(() -> new RuntimeException("Alıcı hesap bulunamadı: " + receiverAccountNo));

        if (sender.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Yetersiz bakiye!");
        }

        // Para Çıkışı
        sender.setBalance(sender.getBalance().subtract(amount));
        accountRepository.save(sender);

        // Para Girişi
        receiver.setBalance(receiver.getBalance().add(amount));
        accountRepository.save(receiver);

        // Kayıtlar (Transactions)
        createTransaction(sender, "TRANSFER_SEND", amount, "To: " + receiverAccountNo, receiverAccountNo);
        createTransaction(receiver, "TRANSFER_RECEIVE", amount, "From: " + senderAccountNo, senderAccountNo);
    }

    @Transactional
    public Customer createCustomer(String username, String email, String firstName, String lastName) {
        Customer customer = new Customer();
        customer.setUsername(username);
        customer.setPassword(passwordEncoder.encode("123456")); // Default password
        customer.setEmail(email);
        customer.setRole("ROLE_CUSTOMER");
        customer.setFirstName(firstName);
        customer.setLastName(lastName);
        customer.setCustomerNo("CUST" + System.currentTimeMillis() % 10000);
        return customerRepository.save(customer);
    }

    @Transactional
    public BankAccount createAccount(Long customerId, String accountNo, BigDecimal initialBalance) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Müşteri bulunamadı"));
        
        BankAccount account = new BankAccount();
        account.setAccountNumber(accountNo);
        account.setAccountName("Vadesiz TL");
        account.setBalance(initialBalance);
        account.setCustomer(customer);
        return accountRepository.save(account);
    }

    @Transactional
    public void depositMoney(String accountNo, BigDecimal amount) {
        BankAccount account = accountRepository.findByAccountNumber(accountNo)
                .orElseThrow(() -> new RuntimeException("Hesap bulunamadı: " + accountNo));
        
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);
        
        createTransaction(account, "DEPOSIT", amount, "Nakit Yatırma", null);
    }

    @Transactional
    public void withdrawMoney(String accountNo, BigDecimal amount) {
        BankAccount account = accountRepository.findByAccountNumber(accountNo)
                .orElseThrow(() -> new RuntimeException("Hesap bulunamadı: " + accountNo));

        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Yetersiz bakiye!");
        }

        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);
        
        createTransaction(account, "WITHDRAW", amount, "Nakit Çekme", null);
    }

    @Transactional(readOnly = true)
    public List<BankAccount> getAccountsByUsername(String username) {
        Customer customer = customerRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Müşteri bulunamadı"));
        return customer.getAccounts();
    }

    public BankAccount getAccountCached(String accountNo) {
        // 1. Önce Redis'e bak
        BankAccount cachedAccount = (BankAccount) redisTemplate.opsForValue().get(ACCOUNT_CACHE_PREFIX + accountNo);
        if (cachedAccount != null) {
            return cachedAccount;
        }

        // 2. Yoksa DB'den oku
        BankAccount account = accountRepository.findByAccountNumber(accountNo)
                .orElseThrow(() -> new RuntimeException("Hesap bulunamadı: " + accountNo));

        // 3. DB'den geleni Redis'e yaz (opsiyonel, CDC zaten yazacak ama ilk sefer için hızlandırır)
        redisTemplate.opsForValue().set(ACCOUNT_CACHE_PREFIX + accountNo, account, 1, java.util.concurrent.TimeUnit.HOURS);

        return account;
    }

    private void createTransaction(BankAccount account, String type, BigDecimal amount, String desc, String counterpart) {
        Transaction tx = new Transaction();
        tx.setAccount(account);
        tx.setType(type);
        tx.setAmount(amount);
        tx.setDescription(desc);
        tx.setCounterpartAccountNo(counterpart);
        transactionRepository.save(tx);
    }
}
