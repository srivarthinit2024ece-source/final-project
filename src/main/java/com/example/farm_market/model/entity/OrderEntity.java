package com.example.farm_market.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "orders")
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "order_id")
    private Integer orderId;

    @Column(name = "ordername")
    private String orderName;

    @ManyToOne
    @JoinColumn(name = " product_id")
    private ProductEntity productEntity;

    @ManyToOne
    @JoinColumn(name = " buyer_id")
    private UserEntity userEntity;

    @Column(name = "quantity ")
    private Integer quantity;

    @Column(name = "total_price")
    private Double price;

    @Column(name = " status ")
    private String status;

}
