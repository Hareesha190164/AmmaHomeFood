package com.ammahomefood.menuservice.repository;

import com.ammahomefood.menuservice.entity.FoodCatagory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoodCatagoryRepository extends JpaRepository<FoodCatagory, Long> {

    public List<FoodCatagory> findByName(Long name);
    public FoodCatagory save(FoodCatagory foodCatagory);
}
