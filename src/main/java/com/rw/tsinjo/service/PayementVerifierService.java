package com.rw.tsinjo.service;

import com.rw.tsinjo.client.VolaClient;
import com.rw.tsinjo.client.VolaPayment;
import com.rw.tsinjo.model.Donation;
import com.rw.tsinjo.repository.DonationRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PayementVerifierService {
  private final DonationRepository donationRepository;
  private final VolaClient volaClient;

  @Value("${vola.api.key}")
  private String volaApiKey;

  @Scheduled(fixedRate = 60000)
  public void checkPaymentStatuses() {
    log.info("Vérification des paiements en cours...");
    List<Donation> donationsToVerify = donationRepository.findAllByPaymentStatus("VERIFYING");

    for (Donation donation : donationsToVerify) {
      try {
        VolaPayment volaPayment =
            volaClient.getPayment(
                volaApiKey,
                donation.getDonor().getEmail(),
                "ORANGE_MONEY",
                donation.getPayment().getPspPaymentId());
        donation.getPayment().setStatus(volaPayment.getVerificationStatus().name());
        donationRepository.save(donation);
        log.info(
            "Paiement {} mis à jour avec le statut: {}",
            donation.getPayment().getId(),
            donation.getPayment().getStatus());
      } catch (Exception e) {
        log.error(
            "Erreur lors de la vérification du paiement {}: {}",
            donation.getPayment().getId(),
            e.getMessage());
      }
    }
  }
}
