package br.com.brunoedubems.EventClean.infrastructure.mapper;

import br.com.brunoedubems.EventClean.core.entities.Evento;
import br.com.brunoedubems.EventClean.infrastructure.dtos.EventoDto;
import org.springframework.stereotype.Component;

@Component
public class EventoDtoMapper {

    public Evento toDomain(EventoDto eventoDto) {

        return new Evento(
               null,
                eventoDto.nome(),
                eventoDto.descricao(),
                eventoDto.dataInicio(),
                eventoDto.dataFim(),
                eventoDto.identificador(),
                eventoDto.localEvento(),
                eventoDto.organizador(),
                eventoDto.capacidade(),
                eventoDto.tipo()
        );
    }

    public EventoDto toDto(Evento evento) {
        return new EventoDto(
                evento.id(),
                evento.nome(),
                evento.descricao(),
                evento.dataInicio(),
                evento.dataFim(),
                evento.identificador(),
                evento.localEvento(),
                evento.organizador(),
                evento.capacidade(),
                evento.tipo()
        );
    }
}
