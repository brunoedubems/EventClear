package br.com.brunoedubems.EventClean.infrastructure.mapper;

import br.com.brunoedubems.EventClean.core.entities.Evento;
import br.com.brunoedubems.EventClean.infrastructure.persistence.EventoEntity;
import org.springframework.stereotype.Component;

@Component
public class EventoEntityMapper {

    public EventoEntity toEntity(Evento evento) {
        return new EventoEntity(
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

    public Evento toDomain(EventoEntity eventoEntity) {
        return new Evento(
                eventoEntity.getId(),
                eventoEntity.getNome(),
                eventoEntity.getDescricao(),
                eventoEntity.getDataInicio(),
                eventoEntity.getDataFim(),
                eventoEntity.getIdentificador(),
                eventoEntity.getLocalEvento(),
                eventoEntity.getOrganizador(),
                eventoEntity.getCapacidade(),
                eventoEntity.getTipo()
        );
    }

}
