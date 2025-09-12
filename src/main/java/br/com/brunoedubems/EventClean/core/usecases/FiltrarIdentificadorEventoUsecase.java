package br.com.brunoedubems.EventClean.core.usecases;

import br.com.brunoedubems.EventClean.core.entities.Evento;

public interface FiltrarIdentificadorEventoUsecase {
    public Evento execute(String identificador);
}
