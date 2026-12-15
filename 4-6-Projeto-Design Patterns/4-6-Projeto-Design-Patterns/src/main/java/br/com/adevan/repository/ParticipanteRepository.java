
package br.com.adevan.repository;

import br.com.adevan.model.Participante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ParticipanteRepository extends JpaRepository<Participante, Long> {

    @Query("SELECT DISTINCT p FROM Participante p LEFT JOIN FETCH p.plataformas")
    List<Participante> findAllComPlataformas();
}
