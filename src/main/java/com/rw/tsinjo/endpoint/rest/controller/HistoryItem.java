package com.rw.tsinjo.endpoint.rest.controller;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigInteger;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class HistoryItem {
  private String type; // 'donation' or 'help'
  private BigInteger amount;
  private LocalDateTime date;

  // Pour les dons
  private String donorName;
  private String donorEmail;
  private String paymentStatus;
  private String paymentMethod;

  // Pour les aides
  private String description;
  private String beneficiaryName;
  private String beneficiaryEmail;
}