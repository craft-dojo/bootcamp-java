package com.cybersoft.uniclub14.entity;

import jakarta.persistence.*;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity(name = "product")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String description;
    private String information;
    private BigDecimal price;
    private Instant createDate;

    @ManyToOne
    @JoinColumn(name = "id_brand")
    private BrandEntity brand;
}
