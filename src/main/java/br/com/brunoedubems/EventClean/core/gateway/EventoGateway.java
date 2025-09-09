package br.com.brunoedubems.EventClean.core.gateway;

import br.com.brunoedubems.EventClean.core.entities.Evento;

import java.util.List;

public interface EventoGateway {
    Evento criarEvento(Evento evento);
    List<Evento> listarEventos();
}
