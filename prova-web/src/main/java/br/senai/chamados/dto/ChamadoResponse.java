package br.senai.chamados.dto;

import br.senai.chamados.entity.Prioridade;
import br.senai.chamados.entity.StatusChamado;

import java.time.LocalDateTime;

public record ChamadoResponse(
        Long id,
        String titulo,
        String descricao,
        String local,
        Prioridade prioridade,
        StatusChamado status,
        LocalDateTime dataAbertura,
        CategoriaResponse categoria
) {
}
