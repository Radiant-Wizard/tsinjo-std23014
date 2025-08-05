package com.rw.tsinjo.model;

import jakarta.persistence.*;
import java.math.BigInteger;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "donation")
public class Donation {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private BigInteger amount;

  @Column(name = "creation_date")
  private LocalDateTime date;

  @ManyToOne
  @JoinColumn(name = "donor_id")
  private Donor donor;

  @OneToOne
  @JoinColumn(name = "payment_id")
  private Payment payment;
}
