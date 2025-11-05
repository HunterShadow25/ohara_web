
package com.oharaweb.oharaw.repository;

import com.oharaweb.oharaw.model.Cliente;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer>{
    
    Cliente findByNome(String id);
}
