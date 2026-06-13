package com.cart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cart.entity.ProductReview;

public interface ProductReviewRepository extends JpaRepository<ProductReview, Long>{

}
