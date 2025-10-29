package com.example.farm_market.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name="users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = " user_id")
    private Integer user_id;

    @Column(name = "name")
    private String name;

    @Column(name = "username")
    private String username;

    @Column(name = " password")
    private String password;

    @Column(name = "role")
    private String role;

   @OneToMany(mappedBy = "products")
    private List<ProductEntity> products;

   @OneToMany(mappedBy = "orders")
    private List<OrderEntity> orders;
}
