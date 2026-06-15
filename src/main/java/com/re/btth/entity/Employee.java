package com.re.btth.entity;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employee")
@Data @Builder @Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@JacksonXmlRootElement(localName = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(name = "full_name")
    private String fullName;

    private String department;
    private Double salary;
}
