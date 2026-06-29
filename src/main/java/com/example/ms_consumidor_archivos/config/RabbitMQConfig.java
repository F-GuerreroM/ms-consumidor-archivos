package com.example.ms_consumidor_archivos.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

@Configuration
public class RabbitMQConfig {

    public static final String COLA_ARCHIVOS = "alertas.archivos.queue";
    public static final String EXCHANGE_HOSPITAL = "hospital.exchange";

    @Bean
    public Queue colaArchivos() {
        return new Queue(COLA_ARCHIVOS, true);
    }

    @Bean
    public TopicExchange hospitalExchange() {
        return new TopicExchange(EXCHANGE_HOSPITAL);
    }    
    
    @Bean
    public Binding bindingArchivos(Queue colaArchivos, TopicExchange hospitalExchange) {
        return BindingBuilder.bind(colaArchivos).to(hospitalExchange).with("alerta.#");
    }
    
    @Bean
    public Binding bindingResumenes(Queue colaArchivos, TopicExchange hospitalExchange) {
        return BindingBuilder.bind(colaArchivos).to(hospitalExchange).with("resumen.vital");
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        return new Jackson2JsonMessageConverter(mapper);
    }
}