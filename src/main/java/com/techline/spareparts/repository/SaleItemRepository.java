package com.techline.spareparts.repository;

import com.techline.spareparts.entity.Product;
import com.techline.spareparts.entity.SaleItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SaleItemRepository extends JpaRepository<SaleItem, Long> {
    List<SaleItem> findBySaleId(Long saleId);

    /** Distinct products purchased by a given customer across all their sales. */
    @Query("SELECT DISTINCT si.product FROM SaleItem si WHERE si.sale.customer.id = :customerId")
    List<Product> findDistinctProductsByCustomerId(@Param("customerId") Long customerId);
}
