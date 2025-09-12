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
        if (eventoGateway.existePorIdentificador(evento.identificador())){
            throw  new RuntimeException("O identificador numero " + evento.identificador() + " já está em uso para outro evento.");
        }
        return eventoGateway.criarEvento(evento);
    }
}
