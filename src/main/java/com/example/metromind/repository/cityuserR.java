

package com.example.metromind.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.metromind.entity.cityuserE;

@Repository
public interface cityuserR extends JpaRepository<cityuserE, Integer> {

    Optional<cityuserE> findByUsername(String username);

}
