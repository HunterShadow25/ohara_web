
package com.oharaweb.oharaw.service;

import com.oharaweb.oharaw.model.Livro;
import com.oharaweb.oharaw.repository.LivroRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LivroService {

    @Autowired
    LivroRepository livroRepository;

    public Livro criar(Livro livro) {

        livro.setId(null);
        livroRepository.save(livro);
        return livro;

    }

    public List<Livro> listarTodos() {

        return livroRepository.findAll();

    }

    public Livro getLivroById(Integer id) {

        return livroRepository.findById(id).orElseThrow();

    }

    public void deletarLivro(Integer id) {

        Livro livro = getLivroById(id);

        livroRepository.deleteById(livro.getId());

    }

    public Livro atualizarLivro(Integer id, Livro livroRequest) {

        Livro livro = getLivroById(id);

        livro.setTitulo(livroRequest.getTitulo());

        livro.setSinopse(livroRequest.getSinopse());

        livro.setGenero(livroRequest.getGenero());

        livro.setAno(livroRequest.getAno());

        livro.setValor(livroRequest.getValor());
        
        livro.setAutor(livroRequest.getAutor());
        livroRepository.save(livro);

        return livro;

    }
}
