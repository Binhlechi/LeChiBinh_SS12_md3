package org.example.ss12.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "supplies")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Supply {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String specification;

    private String provider;

    private Integer quantity = 0;

    private Boolean isDeleted = false;
}
