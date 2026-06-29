package com.example.ms_consumidor_archivos.consumer;

import com.example.ms_consumidor_archivos.model.AlertaMedica;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;

@Component
public class ArchivoConsumer {
   
    private ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());

    @RabbitListener(queues = "alertas.archivos.queue")
    public void generarArchivoAlerta(AlertaMedica alerta) {
        
        System.out.println("📁 Recibida alerta para generar archivo. Paciente ID: " + alerta.getIdPaciente());

        try {            
            String carpetaDestino = "C:/HospitalAlertasAuditoria/";
            String nombreArchivo = "alerta_paciente_" + alerta.getIdPaciente() + "_" + System.currentTimeMillis() + ".json";
            
            File archivoFisico = new File(carpetaDestino + nombreArchivo);
            archivoFisico.getParentFile().mkdirs();

            objectMapper.writerWithDefaultPrettyPrinter().writeValue(archivoFisico, alerta);
            
            System.out.println("✅ Archivo JSON de auditoría generado con éxito en: " + archivoFisico.getAbsolutePath());
            
        } catch (IOException e) {
            System.err.println("❌ Error al generar el archivo JSON: " + e.getMessage());
        }
    }
}