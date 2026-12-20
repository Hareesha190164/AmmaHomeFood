package com.ammahomefood.menuservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FoodCatagory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull
    @Column(unique = true, nullable = false,length = 100)
    private String name;
    @Column(length = 500)
    private String description;
    @Column(columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean active;
    @OneToMany(mappedBy = "categoryId")
    private List<FoodItem> foodItem;

}
