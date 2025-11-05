
package com.oharaweb.oharaw.service;


import com.oharaweb.oharaw.model.Analise;
import com.oharaweb.oharaw.repository.AnaliseRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AnaliseService {

    @Autowired
    AnaliseRepository AnaliseRepository;

    public Analise criar(Analise ana) {

        ana.setId(null);
        AnaliseRepository.save(ana);
        return ana;

    }

    public List<Analise> listar(Integer id) {

        return AnaliseRepository.findByLivroId(id);

    }

    public Analise getAnaliseById(Integer idAnalise) {

        return AnaliseRepository.findById(idAnalise).orElseThrow();

    }

    public Analise atualizarAnalise(Integer id, Analise AnaliseRequest) {

        Analise ana = getAnaliseById(id);

        ana.setTexto(AnaliseRequest.getTexto());

        ana.setNota(AnaliseRequest.getNota());

        AnaliseRepository.save(ana);

        return ana;

    
    }
    public void deletarUmaAnalise(Integer idAnalise) {

        Analise ana = getAnaliseById(idAnalise);

        AnaliseRepository.deleteById(ana.getId());

    }
    

    public void excluirTudoAnalise(Integer idFilme) {
        for (Analise reg : listar(idFilme)) {
            deletarAnalise(reg.getId());
        }

    }

    public void deletarAnalise(Integer idAnalise) {
        Analise ObjEcontrado = AnaliseRepository.findById(idAnalise).orElseThrow();
        AnaliseRepository.deleteById(ObjEcontrado.getId());
    }
}