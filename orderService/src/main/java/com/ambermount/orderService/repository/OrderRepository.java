package com.ambermount.orderService.repository;

import com.ambermount.orderService.model.Order;
import com.ambermount.orderService.model.OrderLineItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.math.BigDecimal;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long>
{
}
