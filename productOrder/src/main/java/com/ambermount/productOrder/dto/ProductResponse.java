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
//This class is to collect response from server to client
public class ProductResponse {
    private String productId;
    private String productName;
    private String productDesc;
    private BigDecimal productPrice;
}
