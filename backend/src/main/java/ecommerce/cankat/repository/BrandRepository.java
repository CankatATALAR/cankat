package ecommerce.cankat.repository;

import ecommerce.cankat.model.Brand;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BrandRepository extends JpaRepository<Brand, String> {
    boolean existsByName(String name);
    Optional<Brand> findByIdAndActiveTrue(String id);
}
