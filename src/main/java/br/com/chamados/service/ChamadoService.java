package br.com.chamados.service;

import br.com.chamados.exception.ChamadoNaoEncontradoException;
import br.com.chamados.model.Chamado;
import br.com.chamados.model.Usuario;
import br.com.chamados.repository.ChamadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChamadoService {
    private final ChamadoRepository repository;
    private final Usuario solicitantePadrao = new Usuario(1, "Vinícius", "vinicius.teste@gmail.com");

    public ChamadoService(ChamadoRepository repository) {
        this.repository = repository;
    }


    public List<Chamado> listarTodos() {
        return repository.findAll();
    }

    public Chamado buscarPorId(long id) {
        return repository.findById(id).orElseThrow(() -> new ChamadoNaoEncontradoException("..."));
    }

    public Chamado abrirChamado(String titulo, String descricao) {
        Chamado novoChamado = new Chamado(titulo, descricao, solicitantePadrao);

        repository.save(novoChamado);

        return novoChamado;
    }

    public Chamado iniciarAtendimento(Long id) {
        Chamado chamado = buscarPorId(id);

        chamado.iniciarAtendimento();

        return repository.save(chamado);
    }

    public Chamado concluirChamado(Long id) {
        Chamado chamado = buscarPorId(id);

        chamado.concluir();

        return repository.save(chamado);
    }
}