package ecommerce.cankat.repository;

import ecommerce.cankat.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, String> {
}
