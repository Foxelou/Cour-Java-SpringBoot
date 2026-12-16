package fr.epsi.bank.bankapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class Account {

    @JsonProperty
    private Long id;
    @JsonProperty
    private String iban;
    @JsonProperty
    private String ownerName;
    @JsonProperty
    private BigDecimal balance;

    public Account(Long id, String iban, String ownerName, BigDecimal balance) {
        this.id = id;
        this.iban = iban;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
