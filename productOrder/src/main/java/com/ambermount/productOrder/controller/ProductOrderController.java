package com.ambermount.productOrder.controller;

import com.ambermount.productOrder.dto.ProductResponse;
import com.ambermount.productOrder.model.Product;
import com.ambermount.productOrder.dto.ProductRequest;
import com.ambermount.productOrder.service.ProductOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/product")
public class ProductOrderController {
     //8. @PostMapping
    //for response we  just write @ResponseStatus
    //9. @ResponseStatus help us to send response code
    //10. @DTO
     // then accept the Request body as new Class which goes under DTO/Entity

    //here I have used Lombok Req Args Constructor
    @Autowired
    private final ProductOrderService productOrderService;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createProduct(@RequestBody ProductRequest productRequest)
    {
        //11. Now we need to create a product so business logic will be implemented in
        //Service layer -
        productOrderService.createProductEntry(productRequest);
    }

    //16. Now to retreive all the stored products
    //but for this we need one more DTO because we woould like to send extra ID also back to client

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> getProduct() {

        return productOrderService.getProductEntry();

    }

   // @PutMapping
   // public void updateProduct(@RequestBody ProductRequest product)
   // {
    //   productOrderService.updateProductEntry(product);
   // }

}
