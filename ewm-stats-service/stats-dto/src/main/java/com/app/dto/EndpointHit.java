package com.app.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EndpointHit {

    private Long id;

    @NotBlank(message = "App name must not be blank")
    private String app;

    @NotBlank(message = "URI must not be blank")
    private String uri;

    @NotBlank(message = "IP must not be blank")
    private String ip;

    @NotNull(message = "Timestamp must not be null")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;
}
