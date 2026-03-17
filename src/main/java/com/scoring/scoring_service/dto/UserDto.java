package com.scoring.scoring_service.dto;

import lombok.*;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private String unc;
    private String name;
    private String phone;
    private String email;
}
