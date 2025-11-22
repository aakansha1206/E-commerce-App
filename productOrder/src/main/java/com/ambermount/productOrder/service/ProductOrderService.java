package com.ambermount.productOrder.service;

import com.ambermount.productOrder.dto.ProductRequest;
import com.ambermount.productOrder.dto.ProductResponse;
import com.ambermount.productOrder.model.Product;
import com.ambermount.productOrder.repository.ProductOrderRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
//we can also use slf4j from lombok to log each operation
@Slf4j
//this is business logic
public class ProductOrderService {

    private final ProductOrderRepo productOrderRepository;
    //12. we have generated a constructor but we can also remove it and use lambok @RequiredArgsConstructor
    public ProductOrderService(ProductOrderRepo productOrderRepository) {
        this.productOrderRepository = productOrderRepository;
    }


    public void createProductEntry(ProductRequest productRequest)
    {
        // 13. First build the model from dto
        Product product = Product.builder()
                .productName(productRequest.getProductName())
                .productDesc(productRequest.getProductDesc())
                .productPrice(productRequest.getProductPrice())
                .build();

        //14. It will just now create the entry into Database using Repository Layer
        productOrderRepository.save(product);

        //15. Log the operation using lombok - slf4j
        log.info("product created: {}", product);



    }

    //This is the method to list all the products into reponse

    public List<ProductResponse> getProductEntry()
    {
        //all the database entries have product model so it will be retrieved as product
        List<Product> products = productOrderRepository.findAll();
        //the products in the list will be streamed as follows where we call one function using lambda
        return products.stream().map(product -> mapProductToProductResponse(product)).toList();
    }

    public ProductResponse mapProductToProductResponse(Product product)
    {
    // this function will create the "Response class" from using product entries from database (adhere)
    // product class using builder()
    return ProductResponse.builder()
                .productId(product.getProductId())
                .productName(product.getProductName())
                .productDesc(product.getProductDesc())
                .productPrice(product.getProductPrice()).build();
    }

  /*  public void updateProductEntry(ProductRequest productRequest)
    {
        Product product =  productOrderRepository.findById();
    } */

}
