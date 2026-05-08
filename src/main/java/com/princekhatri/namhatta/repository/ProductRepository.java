package com.princekhatri.namhatta.repository;

import com.princekhatri.namhatta.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
    @Query(
            "Select p from Product p where "
            + "LOWER(p.name) like LOWER(CONCAT('%',:keyword,'%')) or "
            + "LOWER(p.description) like LOWER(CONCAT('%',:keyword,'%')) or "
            + "LOWER(p.brand) like LOWER(CONCAT('%',:keyword,'%')) or "
            + "LOWER(p.category) like LOWER(CONCAT('%',:keyword,'%')) "

    )
    List<Product> getProductsByKeyword(String keyword);
}
