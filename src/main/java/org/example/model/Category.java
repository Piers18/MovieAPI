package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;
    
    public Category() {
        // Constructor por defecto requerido por Hibernate
    }
    
    public Category(String name) {
        this.name = name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
}
