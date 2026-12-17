package fr.epsi.bank.bankapi.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
public class Account {

    @Id
    @JsonProperty
    private Long id;
    @Column(unique = true)
    private String iban;
    private String ownerName;
    private BigDecimal balance;
    @OneToMany(
            mappedBy = "account",
            cascade = CascadeType.REMOVE
    )
    @JsonIgnore
    private List<Operation> operations;
    @JsonIgnore
    @ManyToMany
    @JoinTable(
            name = "account_offer",
            joinColumns = @JoinColumn(name = "account_id"),
            inverseJoinColumns = @JoinColumn(name = "offer_id")
    )
    private Set<Offer> offers = new HashSet<>();

    public Account(Long id, String iban, String ownerName, BigDecimal balance) {
        this.id = id;
        this.iban = iban;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public Account() { }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public List<Operation> getOperations() {
        return operations;
    }

    public void addOperation(Operation operation) {
        operations.add(operation);
        operation.setAccount(this);
    }

    public Set<Offer> getOffers() {
        return offers;
    }

    public void addOffer(Offer offer) {
        this.offers.add(offer);
        offer.getAccounts().add(this);
    }

    public void removeOffer(Offer offer) {
        this.offers.remove(offer);
        offer.getAccounts().remove(this);
    }
}
