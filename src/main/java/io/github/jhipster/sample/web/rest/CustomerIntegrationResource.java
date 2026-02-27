package io.github.jhipster.sample.web.rest;

import io.github.jhipster.sample.repository.BankAccountRepository;
import io.github.jhipster.sample.service.dto.CustomerDTO;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for integration with the risk-management-platform.
 * Provides customer data (bank accounts with user details) without authentication.
 */
@RestController
@RequestMapping("/api/integration")
@Transactional
public class CustomerIntegrationResource {

    private static final Logger LOG = LoggerFactory.getLogger(CustomerIntegrationResource.class);

    private final BankAccountRepository bankAccountRepository;

    public CustomerIntegrationResource(BankAccountRepository bankAccountRepository) {
        this.bankAccountRepository = bankAccountRepository;
    }

    /**
     * {@code GET  /integration/customers} : get all customers (bank accounts with user details).
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of customers in body.
     */
    @GetMapping("/customers")
    public List<CustomerDTO> getAllCustomers() {
        LOG.debug("REST request to get all Customers for integration");
        return bankAccountRepository.findAllWithEagerRelationships().stream().map(CustomerDTO::new).toList();
    }

    /**
     * {@code GET  /integration/customers/:id} : get a single customer by bank account ID.
     *
     * @param id the id of the bank account.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the customer,
     * or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/customers/{id}")
    public ResponseEntity<CustomerDTO> getCustomer(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Customer for integration : {}", id);
        Optional<CustomerDTO> customer = bankAccountRepository.findOneWithEagerRelationships(id).map(CustomerDTO::new);
        return ResponseUtil.wrapOrNotFound(customer);
    }
}
