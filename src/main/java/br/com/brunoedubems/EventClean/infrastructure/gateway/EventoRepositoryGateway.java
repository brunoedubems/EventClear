package br.com.brunoedubems.EventClean.infrastructure.gateway;

import br.com.brunoedubems.EventClean.core.entities.Evento;
import br.com.brunoedubems.EventClean.core.gateway.EventoGateway;
import br.com.brunoedubems.EventClean.infrastructure.mapper.EventoEntityMapper;
import br.com.brunoedubems.EventClean.infrastructure.persistence.EventoEntity;
import br.com.brunoedubems.EventClean.infrastructure.persistence.EventoRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

@Component
public class EventoRepositoryGateway implements EventoGateway {

    private final EventoRepository eventoRepository;
    private final EventoEntityMapper mapper;

    public EventoRepositoryGateway(EventoRepository eventoRepository, EventoEntityMapper mapper) {
        this.eventoRepository = eventoRepository;
        this.mapper = mapper;
    }


    @Override
    public Evento criarEvento(Evento evento) {
        EventoEntity entity = mapper.toEntity(evento);
        String identificador = geraIndentificador();
        entity.setIdentificador(identificador);
        EventoEntity novoEvento = eventoRepository.save(entity);
        return mapper.toDomain(novoEvento);
    }

    @Override
    public List<Evento> listarEventos() {
        return eventoRepository.findAll()
                .stream().map(mapper::toDomain).toList();
    }

    @Override
    public boolean existePorIdentificador(String identificador) {
        return eventoRepository.findAll()
                .stream()
                .anyMatch(evento -> evento.getIdentificador()
                        .equalsIgnoreCase(identificador));
    }

    @Override
    public Optional<Evento> filtrarPorIdentificador(String identificador) {
        return eventoRepository.findByIdentificador(identificador);
    }

    @Override
    public String geraIndentificador() {
        Random random = new Random();
        StringBuilder indentificadorRandom = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            char letra = (char) ('A' + random.nextInt(26));
            indentificadorRandom.append(letra);
        }
        for (int i = 0; i < 3; i++) {
            int numero = random.nextInt(10);
            indentificadorRandom.append(numero);
        }

        return indentificadorRandom.toString();
    }
}
