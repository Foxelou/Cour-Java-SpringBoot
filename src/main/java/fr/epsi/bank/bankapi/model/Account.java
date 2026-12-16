package fr.epsi.bank.bankapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class Account {

    @JsonProperty
    private long id;
    @JsonProperty
    private String iban;
    @JsonProperty
    private String ownerName;
    @JsonProperty
    private BigDecimal balance;

    public Account(long id, String iban, String ownerName, BigDecimal balance) {
        this.id = id;
        this.iban = iban;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public long getId() {
        return id;
    }

    public String getIban() {
        return iban;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}
