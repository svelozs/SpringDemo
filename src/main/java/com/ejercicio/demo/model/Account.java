package com.ejercicio.demo.model;

import ch.qos.logback.core.status.Status;
import jakarta.persistence.*;
import jdk.jshell.Snippet;
import lombok.*;

import java.io.ObjectInputFilter;
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String accountNumber;
    private String customerName;

    private Double balance;
    @Enumerated(EnumType.STRING)
    private Status status = Status.ACTIVE;

            private enum Status {
                ACTIVE, BLOCKED
            }
}



