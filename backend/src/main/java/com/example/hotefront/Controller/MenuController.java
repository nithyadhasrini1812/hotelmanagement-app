package com.example.hotefront.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotefront.Modal.Menu;
import com.example.hotefront.Service.MenuService;

@RestController
@RequestMapping("/api")

public class MenuController {
     private final MenuService menuservice;
    public MenuController(MenuService menuservice) {
        this.menuservice = menuservice;
    }
    @GetMapping("/menus")
    public ResponseEntity<List<Menu>> getAllMenus() {
        return ResponseEntity.ok(menuservice.getAllMenus());
    }
    @GetMapping("/menus/{id}")
    public ResponseEntity<Menu> getMenuById(@PathVariable Long id) {
        return menuservice.getMenuById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping("/menus")
    public ResponseEntity<Menu> addMenu(@RequestBody Menu menu) {
        return ResponseEntity.status(HttpStatus.CREATED).body(menuservice.addMenu(menu));
    }
    @PutMapping("/menus/{id}")
    public ResponseEntity<Menu> updateMenu(@PathVariable Long id, @RequestBody Menu menu) {
        return menuservice.updateMenu(id, menu)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/menus/{id}")
    public ResponseEntity<String> deleteMenu(@PathVariable Long id) {
        if (menuservice.deleteMenu(id)) {
            return ResponseEntity.ok("Menu deleted");
        }
        return ResponseEntity.notFound().build();
    } 
}
