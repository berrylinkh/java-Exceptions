package com.Aderonke.HospitalManagementSystem.Data.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Setter
@Getter
public class Drug {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID drugId;
    @Column(nullable = false)
    private String drugName;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private int stockQuantity;
}
