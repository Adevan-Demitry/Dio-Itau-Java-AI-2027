package br.com.adevan.controller;

import br.com.adevan.service.RankingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/ranking")
public class RankingController {

    private final RankingService service;

    public RankingController(RankingService service) {
        this.service = service;
    }

    @GetMapping("/plataforma")
    public Map<String, Long> rankingPorPlataforma() {
        return service.rankingPorPlataforma();
    }

    @GetMapping("/modelo-servico")
    public Map<String, Long> rankingPorModeloServico() {
        return service.rankingPorModeloServico();
    }

    @GetMapping("/estado")
    public Map<String, Long> rankingPorEstado() {
        return service.rankingPorEstado();
    }
}