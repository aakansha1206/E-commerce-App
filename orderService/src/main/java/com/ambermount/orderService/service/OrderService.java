package com.ambermount.orderService.service;

import com.ambermount.orderService.dto.OrderLineItemsdto;
import com.ambermount.orderService.dto.OrderRequest;
import com.ambermount.orderService.model.Order;
import com.ambermount.orderService.model.OrderLineItems;
import com.ambermount.orderService.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    public void  placeOrder(OrderRequest orderRequest)
    {

        //firstly create the model data
        Order order = new Order();
        //set the parms for that model
        order.setOrderNumber(UUID.randomUUID().toString());

        // map the incoming array of listed items in dto request to list of items should be part of database model
           // therefore mapToDto function is created

           //orderLineitems is the list which stored the dto to model mapped list for database fields
        List<OrderLineItems> orderLineitems = orderRequest.getOrderLineItemsdto().stream().map(OrderLineItemsdto -> mapToDto(OrderLineItemsdto)).toList();


        //Then finally -> set the order object correctly

           order.setOrderLineItems(orderLineitems);
           orderRepository.save(order);
       }

       // this function will take the orderrequest array of ordered items one by one
       // then convert eacg orderLineItemsDto -> orderLineItems opne by one and send back to the list

       private OrderLineItems mapToDto(OrderLineItemsdto orderLineItemsdto)
            {
                OrderLineItems orderLineItems = new OrderLineItems();
                orderLineItems.setCode(orderLineItemsdto.getSkuCode());
                orderLineItems.setPrice(orderLineItemsdto.getPrice());
                orderLineItems.setQuantity(orderLineItemsdto.getQuantity());
                return orderLineItems;
    }

    public List<Order> getAllOrder()
    {
        return orderRepository.findAll();
    }
}
