package br.com.chamados.controller;

import br.com.chamados.dto.CriarChamadoRequest;
import br.com.chamados.model.Chamado;
import br.com.chamados.service.ChamadoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {
    private final ChamadoService service;

    public ChamadoController(ChamadoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Chamado> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Chamado buscaPorId(@PathVariable long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Chamado abrirChamado(@RequestBody CriarChamadoRequest request) {
        return service.abrirChamado(request.titulo(), request.descricao());
    }

    @PatchMapping("/{id}/iniciar")
    public Chamado iniciarAtendimento(@PathVariable Long id) {
        return service.iniciarAtendimento(id);
    }

    @PatchMapping("/{id}/concluir")
    public Chamado concluirChamado(@PathVariable Long id) {
        return service.concluirChamado(id);
    }
}
