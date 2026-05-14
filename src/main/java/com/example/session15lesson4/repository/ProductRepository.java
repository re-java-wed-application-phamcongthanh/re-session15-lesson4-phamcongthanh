package com.example.session15lesson4.repository;

import com.example.session15lesson4.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Bẫy 2: Kiểm tra số lượng sản phẩm thỏa mãn điều kiện
    long countByCategoryAndStatus(String category, String status);

    // Giải pháp tối ưu: Bulk Update trực tiếp dưới DB
    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.price = p.price * (1 - :discountPercentage / 100) " +
           "WHERE p.category = :categoryName AND p.status = 'ACTIVE'")
    int updatePriceBulk(@Param("categoryName") String categoryName, 
                        @Param("discountPercentage") Double discountPercentage);
}
