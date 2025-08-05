package com.rw.tsinjo.service;

import com.rw.tsinjo.client.VolaClient;
import com.rw.tsinjo.client.VolaPayment;
import com.rw.tsinjo.endpoint.rest.controller.DonationForm;
import com.rw.tsinjo.model.Donation;
import com.rw.tsinjo.model.Donor;
import com.rw.tsinjo.model.Payment;
import com.rw.tsinjo.repository.DonationRepository;
import com.rw.tsinjo.repository.DonorRepository;
import com.rw.tsinjo.repository.PaymentRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DonationService {
  private final DonationRepository donationRepository;
  private final DonorRepository donorRepository;
  private final PaymentRepository paymentRepository;
  private final VolaClient volaClient;

  @Value("${vola.api.key}")
  private String volaApiKey;

  public void createDonation(DonationForm form) {
    // 1. Appeler l'API Vola pour obtenir les détails du paiement
    //    En utilisant la méthode `getPayment` existante.
    VolaPayment paymentDetails =
        volaClient.getPayment(
            volaApiKey,
            form.getDonorEmail(),
            "ORANGE_MONEY", // La pspType est en dur pour l'instant, comme dans votre contrôleur
            form.getPaymentReference());

    // 2. Créer l'entité Donor avec les informations récupérées
    Donor donor = new Donor();
    donor.setFullName(paymentDetails.getFullName());
    donor.setEmail(form.getDonorEmail());
    donorRepository.save(donor);

    // 3. Créer l'entité Payment
    Payment payment = new Payment();
    payment.setAmount(form.getAmount());
    payment.setStatus(paymentDetails.getStatus());
    payment.setCreationDate(LocalDateTime.now());
    payment.setPspPaymentId(paymentDetails.getPspPaymentId());
    paymentRepository.save(payment);

    // 4. Créer l'entité Donation
    Donation donation = new Donation();
    donation.setAmount(form.getAmount());
    donation.setDate(LocalDateTime.now());
    donation.setDonor(donor);
    donation.setPayment(payment);
    donationRepository.save(donation);
  }

  public List<Donation> getAllDonations() {
    return donationRepository.findAll();
  }
}
