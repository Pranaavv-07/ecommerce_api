package com.pranaavv.ecommerce_api.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "orders")   // 👈 change table name

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    @Id
    @GeneratedValue
    private long id;

    private Double totalPrice;

    @OneToMany(cascade = CascadeType.ALL)
    private List<CartItem> cartItems;

}
