package br.com.brunoedubems.EventClean.infrastructure.dtos;

import br.com.brunoedubems.EventClean.core.enums.TipoEvento;

import java.time.LocalDateTime;
import java.util.Date;

public record EventoDto(
        Long id,
        String nome,
        String descricao,
        LocalDateTime dataInicio,
        LocalDateTime dataFim,
        String identificador,
        String localEvento,
        String organizador,
        Integer capacidade,
        TipoEvento tipo
) {
}
