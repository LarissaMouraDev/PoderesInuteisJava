package poderes.demo.service;

import org.springframework.stereotype.Service;
import poderes.demo.model.Poder;
import poderes.demo.repository.PoderRepository;

import java.util.List;

@Service
public class PoderService {
    private final PoderRepository repository;

    public PoderService(PoderRepository repository){
        this.repository = repository;
    }

    public List<Poder> listarPoderesOrdenados(){
        return repository.findAllByOrderByNivelInutilidade();
    }

}
