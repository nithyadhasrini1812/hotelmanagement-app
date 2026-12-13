package com.example.hotefront.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.hotefront.Modal.Menu;
import com.example.hotefront.Repository.MenuRepository;
@Service
public class MenuService {
    

private final MenuRepository menuRepo;

    public MenuService(MenuRepository menuRepo) {
        this.menuRepo = menuRepo;
    }

    public List<Menu> getAllMenus() {
        return menuRepo.findAll();
    }

    public Optional<Menu> getMenuById(Long id) {
        return menuRepo.findById(id);
    }

    public Menu addMenu(Menu menu) {
        return menuRepo.save(menu);
    }

    public Optional<Menu> updateMenu(Long id, Menu newData) {
        return menuRepo.findById(id).map(existing -> {
            existing.setFoodname(newData.getFoodname());
            existing.setCategory(newData.getCategory());
            existing.setPrice(newData.getPrice());
            return menuRepo.save(existing);
        });
    }

    public boolean deleteMenu(Long id) {
        if (!menuRepo.existsById(id)) {
            return false;
        }
        menuRepo.deleteById(id);
        return true;
    }

    


}
