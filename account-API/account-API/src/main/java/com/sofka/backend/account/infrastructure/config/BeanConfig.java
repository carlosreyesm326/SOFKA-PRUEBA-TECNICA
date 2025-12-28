package com.sofka.backend.account.infrastructure.config;

import com.sofka.backend.account.application.consumer.ClienteConsumer;
import com.sofka.backend.account.application.service.CuentaService;
import com.sofka.backend.account.application.service.MovimientoService;
import com.sofka.backend.account.application.service.ReportesServices;
import com.sofka.backend.account.domain.consumer.IClienteConsumer;
import com.sofka.backend.account.domain.repository.ICuentaRepository;
import com.sofka.backend.account.domain.repository.IMovimientoRepository;
import com.sofka.backend.account.domain.service.ICuentaService;
import com.sofka.backend.account.domain.service.IMovimientoService;
import com.sofka.backend.account.domain.service.IReportesServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.util.List;

@Configuration
public class BeanConfig {


    @Bean
    public RestTemplate restTemplate() {

        HttpComponentsClientHttpRequestFactory factory =
                new HttpComponentsClientHttpRequestFactory();

        factory.setConnectionRequestTimeout((int) Duration.ofSeconds(5).toMillis());
        factory.setReadTimeout((int) Duration.ofSeconds(10).toMillis());
        RestTemplate restTemplate = new RestTemplate(factory);
        restTemplate.setInterceptors(List.of(loggingInterceptor()));

        return restTemplate;
    }

    @Bean
    public ClientHttpRequestInterceptor loggingInterceptor() {
        return (request, body, execution) -> {
            System.out.println("Request URI: " + request.getURI());
            System.out.println("Request Method: " + request.getMethod());
            return execution.execute(request, body);
        };
    }

    @Bean
    public ICuentaService cuentaService(
            ICuentaRepository clienteRepository,IClienteConsumer clienteConsumer
    ) {
        return new CuentaService(clienteRepository,clienteConsumer);
    }

    @Bean
    public IClienteConsumer clienteConsumer(
            RestTemplate restTemplate
    ) {
        return new ClienteConsumer(restTemplate);
    }

    @Bean
    public IMovimientoService movimientoService(IMovimientoRepository movimientoRespository, ICuentaService cuentaService){
        return new MovimientoService(movimientoRespository,cuentaService);
    }

    @Bean
    public IReportesServices reportesServices(IMovimientoService movimientoService, ICuentaService cuentaService,IClienteConsumer clienteConsumer ){
        return new ReportesServices(cuentaService,movimientoService, clienteConsumer);
    }

}
