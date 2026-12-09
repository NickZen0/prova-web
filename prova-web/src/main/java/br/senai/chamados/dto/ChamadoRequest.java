package br.senai.chamados.dto;

import br.senai.chamados.entity.Prioridade;
import br.senai.chamados.entity.StatusChamado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChamadoRequest(
        @NotBlank String titulo,
        String descricao,
        @NotBlank String local,
        @NotNull Prioridade prioridade,
        StatusChamado status,
        @NotNull Long categoriaId
) {
}
