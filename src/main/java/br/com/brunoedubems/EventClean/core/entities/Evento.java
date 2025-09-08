package br.com.brunoedubems.EventClean.core.entities;

import br.com.brunoedubems.EventClean.core.enums.TipoEvento;

import java.time.LocalDateTime;
import java.util.Date;

public record Evento(
        Long id,
        String nome,
        String descricao,
        LocalDateTime dataInicio,
        Date dataFim,
        String identificador,
        String localEvento,
        String organizador,
        TipoEvento tipo
) {}
