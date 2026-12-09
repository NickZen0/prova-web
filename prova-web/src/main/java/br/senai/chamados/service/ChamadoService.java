package br.senai.chamados.service;

import br.senai.chamados.dto.CategoriaResponse;
import br.senai.chamados.dto.ChamadoRequest;
import br.senai.chamados.dto.ChamadoResponse;
import br.senai.chamados.entity.Categoria;
import br.senai.chamados.entity.Chamado;
import br.senai.chamados.entity.StatusChamado;
import br.senai.chamados.exception.RecursoNaoEncontradoException;
import br.senai.chamados.repository.CategoriaRepository;
import br.senai.chamados.repository.ChamadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChamadoService {

    @Autowired
    private ChamadoRepository chamadoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    public ChamadoResponse cadastrar(ChamadoRequest dto) {
        Categoria categoria = buscarCategoria(dto.categoriaId());

        Chamado chamado = new Chamado();
        chamado.setTitulo(dto.titulo());
        chamado.setDescricao(dto.descricao());
        chamado.setLocal(dto.local());
        chamado.setPrioridade(dto.prioridade());
        chamado.setCategoria(categoria);
        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now());

        return toResponse(chamadoRepository.save(chamado));
    }

    public List<ChamadoResponse> listar() {
        return chamadoRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public ChamadoResponse buscarPorId(Long id) {
        return toResponse(buscarChamado(id));
    }

    public ChamadoResponse atualizar(Long id, ChamadoRequest dto) {
        Chamado chamado = buscarChamado(id);
        Categoria categoria = buscarCategoria(dto.categoriaId());

        chamado.setTitulo(dto.titulo());
        chamado.setDescricao(dto.descricao());
        chamado.setLocal(dto.local());
        chamado.setPrioridade(dto.prioridade());
        chamado.setStatus(dto.status());
        chamado.setCategoria(categoria);

        return toResponse(chamadoRepository.save(chamado));
    }

    public void excluir(Long id) {
        Chamado chamado = buscarChamado(id);
        chamadoRepository.delete(chamado);
    }

    private Chamado buscarChamado(Long id) {
        return chamadoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Chamado não encontrado"));
    }

    private Categoria buscarCategoria(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada"));
    }

    private ChamadoResponse toResponse(Chamado c) {
        Categoria cat = c.getCategoria();
        return new ChamadoResponse(
                c.getId(),
                c.getTitulo(),
                c.getDescricao(),
                c.getLocal(),
                c.getPrioridade(),
                c.getStatus(),
                c.getDataAbertura(),
                new CategoriaResponse(cat.getId(), cat.getNome(), cat.getDescricao())
        );
    }
}
