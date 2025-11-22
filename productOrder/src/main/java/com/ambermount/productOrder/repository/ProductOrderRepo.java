package com.ambermount.productOrder.repository;
import com.ambermount.productOrder.model.Product;

import org.springframework.data.mongodb.repository.MongoRepository;


//6. Make the interface for Repository which should extend MongoRepository
// first the model or entity class  - product
//second is the primary key datatype - String
public interface ProductOrderRepo extends MongoRepository<Product, String> {
}

//7. Now make repository to expose the request to the HTTP and process the request

