package tr.com.sisbank.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tr.com.sisbank.model.BankAccount;
import tr.com.sisbank.model.Transaction;
import tr.com.sisbank.repository.BankAccountRepository;
import tr.com.sisbank.repository.TransactionRepository;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BankService {

    private final BankAccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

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
