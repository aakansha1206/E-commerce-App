package com.ambermount.orderService.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class OrderLineItemsdto {
    private String     orderNumber;
    private String     skuCode;
    private BigDecimal price;
    private BigDecimal quantity;
}
