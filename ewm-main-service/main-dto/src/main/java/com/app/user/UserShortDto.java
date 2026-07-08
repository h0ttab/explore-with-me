package com.app.user;

import lombok.*;

/**
 * DTO может использоваться для ответов
 */
@Data
@Builder
@AllArgsConstructor
public class UserShortDto {

    private Long id;

    private String name;
}
