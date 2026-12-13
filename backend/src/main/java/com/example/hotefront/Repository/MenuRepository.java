package com.example.hotefront.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hotefront.Modal.Menu;

public interface MenuRepository extends JpaRepository<Menu, Long> {
    
}
