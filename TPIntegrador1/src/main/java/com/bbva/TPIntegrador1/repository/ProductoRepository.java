package com.bbva.TPIntegrador1.repository;

import com.bbva.TPIntegrador1.model.Producto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends MongoRepository<Producto, String> {
}

