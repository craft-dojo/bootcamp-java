package com.cybersoft.uniclub14.entity;

import jakarta.persistence.*;

import lombok.*;

import java.util.List;

@Entity(name = "brand")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BrandEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @OneToMany(mappedBy = "brand")
    private List<ProductEntity> products;
}
