package com.example.session15lesson4.service;

import com.example.session15lesson4.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public String bulkUpdatePrice(String categoryName, Double discountPercentage) {
        // Bẫy 1: Dữ liệu tính toán âm hoặc vô lý
        if (discountPercentage == null || discountPercentage < 0 || discountPercentage > 100) {
            return "Lỗi: Phần trăm giảm giá không hợp lệ (phải từ 0 đến 100).";
        }

        // Bẫy 2: Danh mục rỗng hoặc không có sản phẩm ACTIVE
        long activeCount = productRepository.countByCategoryAndStatus(categoryName, "ACTIVE");
        if (activeCount == 0) {
            return "Lỗi: Không tìm thấy sản phẩm nào ở trạng thái ACTIVE thuộc danh mục '" + categoryName + "' để cập nhật.";
        }

        // Thực thi Bulk Update
        int updatedCount = productRepository.updatePriceBulk(categoryName, discountPercentage);

        return "Cập nhật thành công giá cho " + updatedCount + " sản phẩm thuộc danh mục '" + categoryName + "'.";
    }
}
