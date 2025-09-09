package br.com.brunoedubems.EventClean.core.entities;

import br.com.brunoedubems.EventClean.core.enums.TipoEvento;

import java.time.LocalDateTime;

public record Evento(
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
) {}
