package poderes.demo.repository;


import poderes.demo.model.Poder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface PoderRepository extends  JpaRepository <Poder, Long> {
    List<Poder> findAllByOrderByNivelInutilidade();

}
