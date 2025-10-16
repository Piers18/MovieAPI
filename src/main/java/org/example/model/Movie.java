package org.example.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "movies")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "release_year", nullable = false)
    private int releaseYear;

    @Column(columnDefinition = "TEXT")
    private String synopsis;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "created_date", nullable = false)
    private LocalDateTime createdDate;
    
    public Movie() {
        // Constructor por defecto requerido por Hibernate
    }
    
    public Movie(String name, int releaseYear, String synopsis, Category category, User user) {
        this.name = name;
        this.releaseYear = releaseYear;
        this.synopsis = synopsis;
        this.category = category;
        this.user = user;
        this.createdDate = LocalDateTime.now();
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }
    
    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }
    
    public void setCategory(Category category) {
        this.category = category;
    }
}
