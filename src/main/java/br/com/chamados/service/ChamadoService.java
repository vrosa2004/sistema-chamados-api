package br.com.chamados.service;

import br.com.chamados.model.Chamado;
import br.com.chamados.model.Usuario;
import br.com.chamados.repository.ChamadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChamadoService {
    private final ChamadoRepository repository;
    private long proximoId = 1;
    private final Usuario solicitantePadrao = new Usuario(1, "Vinícius", "vinicius.teste@gmail.com");

    public ChamadoService(ChamadoRepository repository) {
        this.repository = repository;
    }


    public List<Chamado> listarTodos() {
        return repository.listarTodos();
    }

    public Chamado buscarPorId(long id) {
        return repository.buscarPorId(id);
    }

    public Chamado abrirChamado(String titulo, String descricao) {
        Chamado novoChamado = new Chamado(proximoId++, titulo, descricao, solicitantePadrao);

        repository.salvar(novoChamado);

        return novoChamado;
    }
}