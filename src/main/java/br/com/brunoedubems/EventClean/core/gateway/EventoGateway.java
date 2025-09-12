package br.com.brunoedubems.EventClean.core.gateway;

import br.com.brunoedubems.EventClean.core.entities.Evento;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface EventoGateway {
    Optional<Evento> filtrarPorIdentificador(String identificador);

    Evento criarEvento(Evento evento);

    List<Evento> listarEventos();

    boolean existePorIdentificador(String identificador);

    String geraIndentificador();

}
