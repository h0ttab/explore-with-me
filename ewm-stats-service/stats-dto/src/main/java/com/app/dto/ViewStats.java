package com.app.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ViewStats {

    @NotBlank(message = "App name must not be blank")
    private String app;

    @NotBlank(message = "URI must not be blank")
    private String uri;

    private Long hits;
}
