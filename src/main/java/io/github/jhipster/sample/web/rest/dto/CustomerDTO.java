package io.github.jhipster.sample.web.rest.dto;

import java.math.BigDecimal;

/**
 * DTO for exposing bank account data as customer information
 * to external systems (e.g., Risk Management Platform).
 */
public class CustomerDTO {

    private Long id;
    private String name;
    private BigDecimal balance;
    private String userLogin;

    public CustomerDTO() {}

    public CustomerDTO(Long id, String name, BigDecimal balance, String userLogin) {
        this.id = id;
        this.name = name;
        this.balance = balance;
        this.userLogin = userLogin;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public String getUserLogin() {
        return userLogin;
    }

    public void setUserLogin(String userLogin) {
        this.userLogin = userLogin;
    }
}
