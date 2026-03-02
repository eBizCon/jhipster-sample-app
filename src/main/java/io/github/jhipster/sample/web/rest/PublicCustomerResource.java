package io.github.jhipster.sample.web.rest;

import io.github.jhipster.sample.domain.BankAccount;
import io.github.jhipster.sample.repository.BankAccountRepository;
import io.github.jhipster.sample.web.rest.dto.CustomerDTO;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

/**
 * Public REST controller for exposing customer (bank account) data
 * without authentication. Used by external systems such as the
 * Risk Management Platform.
 */
@RestController
@RequestMapping("/api/public/customers")
@Transactional(readOnly = true)
public class PublicCustomerResource {

    private static final Logger LOG = LoggerFactory.getLogger(PublicCustomerResource.class);

    private final BankAccountRepository bankAccountRepository;

    public PublicCustomerResource(BankAccountRepository bankAccountRepository) {
        this.bankAccountRepository = bankAccountRepository;
    }

    /**
     * {@code GET  /api/public/customers} : get all customers (bank accounts).
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of customers in body.
     */
    @GetMapping("")
    public List<CustomerDTO> getAllCustomers() {
        LOG.debug("REST request to get all Customers (public)");
        return bankAccountRepository.findAllWithEagerRelationships().stream().map(this::toCustomerDTO).collect(Collectors.toList());
    }

    /**
     * {@code GET  /api/public/customers/:id} : get the "id" customer (bank account).
     *
     * @param id the id of the customer to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the customer,
     * or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CustomerDTO> getCustomer(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Customer : {} (public)", id);
        Optional<CustomerDTO> customer = bankAccountRepository.findOneWithEagerRelationships(id).map(this::toCustomerDTO);
        return customer.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    private CustomerDTO toCustomerDTO(BankAccount bankAccount) {
        return new CustomerDTO(
            bankAccount.getId(),
            bankAccount.getName(),
            bankAccount.getBalance(),
            bankAccount.getUser() != null ? bankAccount.getUser().getLogin() : null
        );
    }
}
