package br.com.brunoedubems.EventClean.infrastructure.beans;

import br.com.brunoedubems.EventClean.core.gateway.EventoGateway;
import br.com.brunoedubems.EventClean.core.usecases.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public CriarEventoUseCase criarEventoUseCase(EventoGateway eventoGateway) {
        return new CriarEventoUseCaseImpl(eventoGateway);
    }

    @Bean
    public BuscarEventoUseCaseImpl buscarEventoCase(EventoGateway eventoGateway) {
        return new BuscarEventoUseCaseImpl(eventoGateway);
    }

    @Bean
    public FiltrarIdentificadorEventoUsecase filtrarIdentificadorEventoUsecase(EventoGateway eventoGateway) {
        return new FiltrarIdentificadorEventoUsecaseImpl(eventoGateway);
    }
    @Bean
    public NumeroRandomUseCaseImp numeroRandomUseCaseImp(EventoGateway eventoGateway) {
        return new NumeroRandomUseCaseImp(eventoGateway);
    }
}
