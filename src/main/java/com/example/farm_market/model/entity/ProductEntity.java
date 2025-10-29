package com.example.farm_market.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "product")
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id ")
    private Integer productid;

    @Column(name = "product_name")
    private String name;

    @Column(name = " category")
    private String category;

    @Column(name = "price")
    private Double price;

    @Column(name=" stock_quantity ")
    private Integer quantity;

    @ManyToOne
    @JoinColumn(name=" farmer_id")
    private UserEntity userEntity;

    @OneToMany
    @JoinColumn(name="product")
    private List<OrderEntity> orders;

}
