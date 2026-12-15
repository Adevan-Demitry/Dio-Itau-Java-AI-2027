
package br.com.adevan.service;

import br.com.adevan.client.ViaCepClient;
import br.com.adevan.model.Endereco;
import br.com.adevan.model.Participante;
import br.com.adevan.repository.ParticipanteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ParticipanteService {

    private final ParticipanteRepository repository;
    private final ViaCepClient viaCepClient;

    public ParticipanteService(
            ParticipanteRepository repository,
            ViaCepClient viaCepClient) {
        this.repository = repository;
        this.viaCepClient = viaCepClient;
    }

    public Participante salvar(Participante participante) {

        Endereco endereco = viaCepClient.consultarCep(participante.getCep());

        participante.setEstado(endereco.getUf());

        return repository.save(participante);
    }

    public List<Participante> listarTodos() {
        return repository.findAllComPlataformas();
    }

    public Optional<Participante> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void excluirPorId(Long id) {
        repository.deleteById(id);
    }
}
