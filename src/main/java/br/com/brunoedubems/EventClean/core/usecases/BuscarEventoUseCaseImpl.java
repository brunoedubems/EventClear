package br.com.brunoedubems.EventClean.core.usecases;

import br.com.brunoedubems.EventClean.core.entities.Evento;
import br.com.brunoedubems.EventClean.core.gateway.EventoGateway;

import java.util.List;

public class BuscarEventoUseCaseImpl implements BuscarEventoUseCase {

    private final EventoGateway eventoGateway;

    public BuscarEventoUseCaseImpl(EventoGateway eventoGateway) {
        this.eventoGateway = eventoGateway;
    }

    @Override
    public List<Evento> execute() {
        return eventoGateway.listarEventos();
    }
}
