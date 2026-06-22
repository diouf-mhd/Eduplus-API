package sn.ipd.eduplus.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErrorResponse {
    private String statut;
    private String message;
    private LocalDateTime timestamp;
}