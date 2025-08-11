package ecommerce.cankat.repository;

import ecommerce.cankat.model.ProductPhoto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductPhotoRepository extends JpaRepository<ProductPhoto, String> {
}
