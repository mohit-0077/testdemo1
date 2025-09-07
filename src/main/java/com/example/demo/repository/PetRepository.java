package com.example.demo.repository;

import com.example.demo.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PetRepository extends JpaRepository<Pet, Long> {
    List<Pet> findBySpecies(String species);
    List<Pet> findByBreed(String breed);
    List<Pet> findByAgeLessThanEqual(Integer age);
    List<Pet> findByType(String type);
}
