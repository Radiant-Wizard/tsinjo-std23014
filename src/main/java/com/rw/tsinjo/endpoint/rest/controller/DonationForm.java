package com.rw.tsinjo.endpoint.rest.controller;

import java.math.BigInteger;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class DonationForm {
  private String donorEmail;
  private BigInteger amount;
  private String paymentReference;
}
