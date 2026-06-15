package com.re.btth.dto;

import lombok.*;
import org.springframework.stereotype.Component;

@Component
@Data @Builder @Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class EmployeeDto {
    private String fullName;
    private String department;
    private Double salary;
}
