package com.invyra.core.item.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

import com.invyra.core.base.entity.BaseEntity;

@Entity
@Table(name = "item", schema = "core")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItemEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "description")
    private String description;

    @Column(name = "base_price", nullable = false)
    private BigDecimal basePrice;

    // @Column(name = "quantity", nullable = false)
    // private Integer quantity;

    // @ManyToOne(fetch = FetchType.LAZY)
    // @JoinColumn(name = "category_id", nullable = false)
    // private Category category;

    // @ManyToOne(fetch = FetchType.LAZY)
    // @JoinColumn(name = "supplier_id", nullable = false)
    // private Supplier supplier;

}