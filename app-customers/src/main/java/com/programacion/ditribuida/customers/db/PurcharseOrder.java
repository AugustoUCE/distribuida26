package com.programacion.ditribuida.customers.db;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "purcharse_order")
@Getter
@Setter
public class PurcharseOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDate placedOn;
    private LocalDate deliveredOn;
    private BigDecimal total;

    @JoinColumn(name = "customer_id")
    @ManyToOne
    private Customer customer;


}
