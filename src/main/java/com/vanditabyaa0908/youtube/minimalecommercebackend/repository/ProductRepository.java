package com.vanditabyaa0908.youtube.minimalecommercebackend.repository;

import com.vanditabyaa0908.youtube.minimalecommercebackend.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {
}
