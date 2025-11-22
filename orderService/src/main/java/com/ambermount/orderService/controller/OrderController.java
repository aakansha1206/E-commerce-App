package com.ambermount.orderService.controller;

import com.ambermount.orderService.dto.OrderLineItemsdto;
import com.ambermount.orderService.dto.OrderRequest;
import com.ambermount.orderService.model.Order;
import com.ambermount.orderService.model.OrderLineItems;
import com.ambermount.orderService.service.OrderService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public String createOrder(@RequestBody OrderRequest orderRequest)
  {
       orderService.placeOrder(orderRequest);
       return "order placed successfully";
  }

  @GetMapping
  public List<Order> getAll() {
        return orderService.getAllOrder();
  }


}
