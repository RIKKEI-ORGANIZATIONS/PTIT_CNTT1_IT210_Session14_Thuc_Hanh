package org.example.banking.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "transaction_logs")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TransactionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long fromAccountId;

    private Long toAccountId;

    private double amount;

    private String status;

    private LocalDateTime createdAt;
}