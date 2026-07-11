package com.asdf.hamburgerkiosk.repository;

import com.asdf.hamburgerkiosk.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MenuRepository extends JpaRepository<Menu, String> {
    Optional<Menu> findByName(String name);
    boolean existsByName(String name);
}
