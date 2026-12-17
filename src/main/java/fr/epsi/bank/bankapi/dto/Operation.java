package fr.epsi.bank.bankapi.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
public class Operation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private OperationType operationType;
    private BigDecimal montant;
    private Instant date;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;


    public Operation(Account account, Instant date, BigDecimal montant, OperationType operationType) {
        this.account = account;
        this.date = date;
        this.montant = montant;
        this.operationType = operationType;
    }

    public Operation(OperationType operationType, BigDecimal montant, Account account) {
        this.operationType = operationType;
        this.montant = montant;
        this.account = account;
        this.date = Instant.now();
    }

    public Operation() { }

    public Long getId() {
        return id;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public Instant getDate() {
        return date;
    }

    public void setDate(Instant date) {
        this.date = date;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public OperationType getOperationType() {
        return operationType;
    }

    public void setOperationType(OperationType operationType) {
        this.operationType = operationType;
    }
}
