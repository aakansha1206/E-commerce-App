package com.ambermount.productOrder.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

//This class is for actual request we get from client
public class ProductRequest {
    private String productName;
    private String productDesc;
    private BigDecimal productPrice;

}
