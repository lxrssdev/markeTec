package org.lxrssdev.app.marketec.repositories;

import org.lxrssdev.app.marketec.entities.SellerReview;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SellerReviewerRepository extends JpaRepository<SellerReview, Long> {
    
}
