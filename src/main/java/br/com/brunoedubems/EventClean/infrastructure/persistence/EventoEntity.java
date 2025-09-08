package br.com.brunoedubems.EventClean.infrastructure.persistence;

import br.com.brunoedubems.EventClean.core.enums.TipoEvento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Eventos")
public class EventoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String descricao;

    @Column(name = "data_inicio")
    private LocalDateTime dataInicio;

    @Column(name = "data_fim")
    private Date dataFim;
    private String identificador;

    @Column(name = "local_evento")
    private String localEvento;
    private String organizador;

    @Enumerated(EnumType.STRING)
    private TipoEvento tipo;
}
