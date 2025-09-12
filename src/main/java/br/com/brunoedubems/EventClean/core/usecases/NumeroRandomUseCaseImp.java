package br.com.brunoedubems.EventClean.core.usecases;

import br.com.brunoedubems.EventClean.core.gateway.EventoGateway;

public class NumeroRandomUseCaseImp implements NumeroRandomUseCase{

    private final EventoGateway eventoGateway;

    public NumeroRandomUseCaseImp(EventoGateway eventoGateway) {
        this.eventoGateway = eventoGateway;
    }

    @Override
    public String execute() {
        return eventoGateway.geraIndentificador();
    }
}
