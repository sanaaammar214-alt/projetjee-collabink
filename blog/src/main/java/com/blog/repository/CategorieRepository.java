package com.blog.repository;

import com.blog.model.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Long> {
    
    @Query("SELECT COUNT(a) FROM Article a WHERE a.categorie.id = :categorieId")
    Long countArticlesByCategorieId(Long categorieId);
}
