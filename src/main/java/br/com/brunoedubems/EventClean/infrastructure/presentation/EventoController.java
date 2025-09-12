package br.com.brunoedubems.EventClean.infrastructure.presentation;

import br.com.brunoedubems.EventClean.core.entities.Evento;
import br.com.brunoedubems.EventClean.core.usecases.BuscarEventoUseCase;
import br.com.brunoedubems.EventClean.core.usecases.CriarEventoUseCase;
import br.com.brunoedubems.EventClean.core.usecases.FiltrarIdentificadorEventoUsecase;
import br.com.brunoedubems.EventClean.infrastructure.dtos.EventoDto;
import br.com.brunoedubems.EventClean.infrastructure.mapper.EventoDtoMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/")
public class EventoController {

    private final CriarEventoUseCase criarEventoUseCase;
    private final BuscarEventoUseCase buscarEventoUseCase;
    private final EventoDtoMapper eventoDtoMapper;
    private final FiltrarIdentificadorEventoUsecase filtrarIdentificadorEventoUsecase;

    public EventoController(CriarEventoUseCase criarEventoUseCase, BuscarEventoUseCase buscarEventoUseCase, EventoDtoMapper eventoDtoMapper, FiltrarIdentificadorEventoUsecase filtrarIdentificadorEventoUsecase) {
        this.criarEventoUseCase = criarEventoUseCase;
        this.buscarEventoUseCase = buscarEventoUseCase;
        this.eventoDtoMapper = eventoDtoMapper;
        this.filtrarIdentificadorEventoUsecase = filtrarIdentificadorEventoUsecase;
    }


    @PostMapping("criarevento")
    public ResponseEntity<Map<String, Object>> criarEvento(@RequestBody EventoDto eventoDto) {
        Evento novoEvento = criarEventoUseCase.execute(eventoDtoMapper.toDomain(eventoDto));
        Map<String, Object> response = new HashMap<>();
        response.put("Mensagem: ", "Evento cadastrado com sucesso no banco de dados");
        response.put("Dados do evento: ", eventoDtoMapper.toDto(novoEvento));
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public List<EventoDto> listaEvento() {
        return buscarEventoUseCase.execute()
                .stream().map(eventoDtoMapper::toDto).toList();
    }

    @GetMapping("/identificador/{identificador}")
    public ResponseEntity<Evento> buscarPorIdentificador(@PathVariable String identificador) {
        Evento evento = filtrarIdentificadorEventoUsecase.execute(identificador);
        return ResponseEntity.ok(evento);
    }
}
