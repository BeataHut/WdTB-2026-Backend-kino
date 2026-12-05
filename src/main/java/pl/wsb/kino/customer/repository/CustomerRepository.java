
package pl.wsb.kino.customer.repository;

import pl.wsb.kino.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}