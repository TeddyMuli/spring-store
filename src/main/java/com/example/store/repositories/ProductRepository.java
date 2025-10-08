package com.example.store.repositories;

import com.example.store.models.Product;
import org.springframework.data.repository.CrudRepository;

public  class ProductRepository extends CrudRepository<Product, Long> {
}
