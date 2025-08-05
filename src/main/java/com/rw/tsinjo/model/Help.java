package com.rw.tsinjo.model;

import jakarta.persistence.*;
import java.math.BigInteger;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@Entity
@Table(name = "help")
public class Help {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private BigInteger amount;

  @Column(name = "creation_date")
  private LocalDateTime date;

  private String description;
  @ManyToOne private Beneficiary beneficiary;
  @OneToOne private Payment payment;
}
