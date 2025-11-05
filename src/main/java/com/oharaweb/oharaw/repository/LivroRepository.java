
package com.oharaweb.oharaw.repository;

import com.oharaweb.oharaw.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Integer> {
    
}
