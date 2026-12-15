
package br.com.adevan.service;

import br.com.adevan.model.Participante;
import br.com.adevan.model.Plataforma;
import br.com.adevan.repository.ParticipanteRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class RankingService {

    private final ParticipanteRepository repository;

    public RankingService(ParticipanteRepository repository) {
        this.repository = repository;
    }

    public Map<String, Long> rankingPorPlataforma() {
        return ordenarRanking(
                repository.findAll().stream()
                        .flatMap(p -> p.getPlataformas().stream())
                        .collect(Collectors.groupingBy(
                                Plataforma::getPlataforma,
                                Collectors.counting()
                        ))
        );
    }

    public Map<String, Long> rankingPorModeloServico() {
        return ordenarRanking(
                repository.findAll().stream()
                        .flatMap(p -> p.getPlataformas().stream())
                        .collect(Collectors.groupingBy(
                                Plataforma::getModeloServico,
                                Collectors.counting()
                        ))
        );
    }

    public Map<String, Long> rankingPorEstado() {
        return ordenarRanking(
                repository.findAll().stream()
                        .collect(Collectors.groupingBy(
                                Participante::getEstado,
                                Collectors.counting()
                        ))
        );
    }

    private Map<String, Long> ordenarRanking(Map<String, Long> ranking) {
        return ranking.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }
}
