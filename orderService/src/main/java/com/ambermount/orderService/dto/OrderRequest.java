package com.ambermount.orderService.dto;

import com.ambermount.orderService.model.OrderLineItems;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class OrderRequest {
    private List<OrderLineItemsdto> orderLineItemsdto;
}
