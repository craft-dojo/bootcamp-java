package com.cybersoft.uniclub14.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity(name = "variant")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VariantEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int sku;

    private String images;
    private int quantity;
    private BigDecimal price;
    private Instant createDate;

    @ManyToOne
    @JoinColumn(name = "id_product")
    private ProductEntity product;

    @ManyToOne
    @JoinColumn(name = "id_color")
    private ColorEntity color;

    @ManyToOne
    @JoinColumn(name = "id_size")
    private SizeEntity size;
}
