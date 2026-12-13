package com.example.hotefront.Modal;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "menu")

public class Menu {

@Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String foodname;
    private String category;
    private Long price;

    public Menu() {
    }

    public Menu(String foodname, String category, Long price) {
        this.foodname = foodname;
        this.category = category;
        this.price = price;
    }
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getFoodname() { 
        return foodname;
    }
    public void setFoodname(String foodname) {
        this.foodname = foodname;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public Long getPrice() {
        return price;
    }
    public void setPrice(Long price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Menu [id=" + id + ", foodname=" + foodname + ", category=" + category + ", price=" + price + "]";
    }

    
}
