package br.com.brunoedubems.EventClean.core.usecases;

import br.com.brunoedubems.EventClean.core.entities.Evento;
import br.com.brunoedubems.EventClean.core.gateway.EventoGateway;


public class CriarEventoUseCaseImpl implements CriarEventoUseCase {

    private final EventoGateway eventoGateway;

    public CriarEventoUseCaseImpl(EventoGateway eventoGateway) {
        this.eventoGateway = eventoGateway;
    }

    @Override
    public Evento execute(Evento evento) {
        return eventoGateway.criarEvento(evento);
    }
}
