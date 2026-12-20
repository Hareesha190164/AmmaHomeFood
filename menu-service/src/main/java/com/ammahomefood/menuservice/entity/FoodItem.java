package com.ammahomefood.menuservice.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FoodItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long categoryId;
    @Column(nullable = false, length = 150)
    private String name;
    @Column(nullable = true,length = 500)
    private String description;
    @Column(nullable = false,precision = 10,scale=2)
    private BigDecimal price;
    @Column(columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean available;
    @Column(updatable = false)
    private LocalDateTime createdAt;
    @Column(updatable = true)
    private LocalDateTime updatedAt;
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(nullable = false)
    private FoodCatagory foodCatagory;

}

