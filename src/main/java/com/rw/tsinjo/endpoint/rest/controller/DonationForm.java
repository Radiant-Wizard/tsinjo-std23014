package com.rw.tsinjo.endpoint.rest.controller;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class DonationForm {
  private String donorEmail;
  private BigInteger amount;
  private String paymentReference;
}
