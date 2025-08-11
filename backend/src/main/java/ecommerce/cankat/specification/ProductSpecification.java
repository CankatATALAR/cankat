package ecommerce.cankat.specification;

import ecommerce.cankat.dto.ProductFilterRequestDTO;
import ecommerce.cankat.model.Product;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;


public class ProductSpecification {

    public static Specification<Product> filterProducts(ProductFilterRequestDTO productFilterRequestDTO){
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Only active products
            predicates.add(criteriaBuilder.isTrue(root.get("active")));

            if(productFilterRequestDTO.getCategoryId() != null && !productFilterRequestDTO.getCategoryId().isEmpty()){
                predicates.add(criteriaBuilder
                        .equal(root
                                .get("category")
                                .get("id"), productFilterRequestDTO.getCategoryId()));
            }

            if(productFilterRequestDTO.getBrandId() != null && !productFilterRequestDTO.getBrandId().isEmpty()){
                predicates.add(criteriaBuilder
                        .equal(root
                                .get("brand")
                                .get("id"), productFilterRequestDTO.getBrandId()));
            }

            if(productFilterRequestDTO.getMinPrice() != null){
                predicates.add(criteriaBuilder
                        .greaterThanOrEqualTo(root
                                .get("price"), productFilterRequestDTO.getMinPrice()));
            }

            if(productFilterRequestDTO.getMaxPrice() != null){
                predicates.add(criteriaBuilder
                        .lessThanOrEqualTo(root
                                .get("price"), productFilterRequestDTO.getMaxPrice()));
            }

            if(productFilterRequestDTO.getMinRating() != null){
                if(productFilterRequestDTO.getMinRating() >= 0 && productFilterRequestDTO.getMinRating() <= 5){
                    predicates.add(criteriaBuilder
                            .greaterThanOrEqualTo(root.get("rating"), productFilterRequestDTO.getMinRating()));
                }
            }

            if(productFilterRequestDTO.getMaxRating() != null){
                if(productFilterRequestDTO.getMaxRating() >= 0 && productFilterRequestDTO.getMaxRating() <= 5){
                    predicates.add(criteriaBuilder
                            .lessThanOrEqualTo(root.get("rating"), productFilterRequestDTO.getMaxRating()));
                }
            }


            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

}
