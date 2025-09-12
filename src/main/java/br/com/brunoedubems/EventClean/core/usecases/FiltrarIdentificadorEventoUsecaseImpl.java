package br.com.brunoedubems.EventClean.core.usecases;

import br.com.brunoedubems.EventClean.core.entities.Evento;
import br.com.brunoedubems.EventClean.core.gateway.EventoGateway;
import br.com.brunoedubems.EventClean.infrastructure.exceptions.NotFoundEventExeption;


public class FiltrarIdentificadorEventoUsecaseImpl implements FiltrarIdentificadorEventoUsecase {

    private final EventoGateway eventoGateway;

    public FiltrarIdentificadorEventoUsecaseImpl(EventoGateway eventoGateway) {
        this.eventoGateway = eventoGateway;
    }

    @Override
    public Evento execute(String identificador) {
        return eventoGateway.filtrarPorIdentificador(identificador).orElseThrow(
                () -> new NotFoundEventExeption("Evento com identificador: " + identificador + " não encontrado")
        );
    }
}
