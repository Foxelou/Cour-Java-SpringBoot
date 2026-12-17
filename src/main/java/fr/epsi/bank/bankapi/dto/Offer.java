package fr.epsi.bank.bankapi.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Offer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String code;
    private String libelle;
    private BigDecimal mensualCost;

    @ManyToMany(mappedBy = "offers") // TODO a finir de completer
    @JsonIgnore
    private Set<Account> accounts = new HashSet<>();

    public Offer() { }

    public Offer(String code, String libelle, BigDecimal mensualCost) {
        this.code = code;
        this.libelle = libelle;
        this.mensualCost = mensualCost;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public BigDecimal getMensualCost() {
        return mensualCost;
    }

    public void setMensualCost(BigDecimal mensualCost) {
        this.mensualCost = mensualCost;
    }

    public Set<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(Set<Account> accounts) {
        this.accounts = accounts;
    }
}
