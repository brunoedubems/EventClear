package br.com.brunoedubems.EventClean.core.usecases;

import br.com.brunoedubems.EventClean.core.entities.Evento;

import java.util.List;

public interface BuscarEventoUseCase {
    public List<Evento> execute ();

}
