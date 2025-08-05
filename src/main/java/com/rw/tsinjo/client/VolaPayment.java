package com.rw.tsinjo.client;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class VolaPayment {
  private String id;
  private PspPayment pspPayment;
  private LocalDateTime creationInstant;
  private LocalDateTime lastPspVerificationInstant;
  private int verificationAttemptNb;
  private User payer;
  private Application application;
  private VerificationStatus verificationStatus;

  // Méthodes d'accès ajoutées pour la compatibilité avec le DonationService
  public String getFullName() {
    return this.payer.getFullName();
  }

  public String getPspPaymentId() {
    return this.pspPayment.getId();
  }

  public String getStatus() {
    return this.verificationStatus.name();
  }

  @Getter
  @Setter
  public static class PspPayment {
    private String pspType;
    private String id;
    private int amount;
    private LocalDateTime creationInstant;
  }

  @Getter
  @Setter
  public static class User {
    private String email;
    private String fullName; // <-- Champ ajouté pour récupérer le nom du donateur
  }

  @Getter
  @Setter
  public static class Application {
    private String name;
    private String apiKey;
  }

  public enum VerificationStatus {
    VERIFYING,
    SUCCEEDED,
    FAILED
  }
}
