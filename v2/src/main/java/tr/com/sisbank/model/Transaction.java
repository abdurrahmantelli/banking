package tr.com.sisbank.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "account_id")
    @JsonIgnoreProperties("transactions")
    private BankAccount account;

    private String type; // DEPOSIT, WITHDRAW, TRANSFER_SEND, TRANSFER_RECEIVE
    
    private BigDecimal amount;
    
    private String description;
    
    private LocalDateTime timestamp = LocalDateTime.now();
    
    private String counterpartAccountNo;
}
