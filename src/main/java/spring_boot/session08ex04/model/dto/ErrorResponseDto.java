package spring_boot.session08ex04.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ErrorResponseDto {
    private Integer status;

    private String error;

    private String message;

    private LocalDateTime timestamp;
}
