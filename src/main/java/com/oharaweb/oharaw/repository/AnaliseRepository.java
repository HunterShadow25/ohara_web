
package com.oharaweb.oharaw.repository;


import com.oharaweb.oharaw.model.Analise;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnaliseRepository extends JpaRepository<Analise, Integer> {
    
    
    List<Analise> findByLivroId(Integer id);
}