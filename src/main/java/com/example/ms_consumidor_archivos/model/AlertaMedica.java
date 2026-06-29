package com.example.ms_consumidor_archivos.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AlertaMedica {
    private Long idPaciente;
    private String tipoAlerta;
    private String mensaje;
    private LocalDateTime fechaHora;
    private Integer ritmoCardiaco;
    private String presionArterial;
}