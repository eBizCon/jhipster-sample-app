package io.github.jhipster.sample.service.dto;

import io.github.jhipster.sample.domain.BankAccount;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * A DTO representing a customer with bank account information,
 * used for integration with the risk-management-platform.
 */
public class CustomerDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long id;
    private String bankAccountName;
    private BigDecimal balance;
    private String userLogin;
    private String userFirstName;
    private String userLastName;
    private String userEmail;

    public CustomerDTO() {
        // Empty constructor needed for Jackson.
    }

    public CustomerDTO(BankAccount bankAccount) {
        this.id = bankAccount.getId();
        this.bankAccountName = bankAccount.getName();
        this.balance = bankAccount.getBalance();
        if (bankAccount.getUser() != null) {
            this.userLogin = bankAccount.getUser().getLogin();
            this.userFirstName = bankAccount.getUser().getFirstName();
            this.userLastName = bankAccount.getUser().getLastName();
            this.userEmail = bankAccount.getUser().getEmail();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBankAccountName() {
        return bankAccountName;
    }

    public void setBankAccountName(String bankAccountName) {
        this.bankAccountName = bankAccountName;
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

    public String getUserFirstName() {
        return userFirstName;
    }

    public void setUserFirstName(String userFirstName) {
        this.userFirstName = userFirstName;
    }

    public String getUserLastName() {
        return userLastName;
    }

    public void setUserLastName(String userLastName) {
        this.userLastName = userLastName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CustomerDTO{" +
            "id=" + id +
            ", bankAccountName='" + bankAccountName + '\'' +
            ", balance=" + balance +
            ", userLogin='" + userLogin + '\'' +
            ", userFirstName='" + userFirstName + '\'' +
            ", userLastName='" + userLastName + '\'' +
            ", userEmail='" + userEmail + '\'' +
            "}";
    }
}
