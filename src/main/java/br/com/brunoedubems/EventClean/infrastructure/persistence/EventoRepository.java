package br.com.brunoedubems.EventClean.infrastructure.persistence;

import br.com.brunoedubems.EventClean.core.entities.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EventoRepository extends JpaRepository<EventoEntity, Long> {
    Optional<Evento> findByIdentificador(String identificador);
}
