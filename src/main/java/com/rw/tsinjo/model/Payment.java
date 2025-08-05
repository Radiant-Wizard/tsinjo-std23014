package com.rw.tsinjo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigInteger;

@Getter
@Setter
@Entity
@Table
public class Payment {
  @Id private String id;

  private BigInteger amount;

  private String pspPaymentId; // This is the ID used to verify with Vola API

  private String status; // VERIFYING, SUCCEEDED, FAILED

  private java.time.LocalDateTime creationDate;

  public enum VerificationStatus {
    VERIFYING,
    SUCCEEDED,
    FAILED
  }
}
