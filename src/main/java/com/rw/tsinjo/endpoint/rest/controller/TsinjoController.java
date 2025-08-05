package com.rw.tsinjo.endpoint.rest.controller;

import com.rw.tsinjo.model.Donation;
import com.rw.tsinjo.model.Help;
import com.rw.tsinjo.service.DonationService;
import com.rw.tsinjo.service.HelpService;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class TsinjoController {
  private final DonationService donationService;
  private final HelpService helpService;

  @GetMapping("/")
  public String showHomePage(Model model) {
    List<Donation> donations = donationService.getAllDonations();
    List<Help> helps = helpService.getAllHelps();

    List<HistoryItem> historyList = new ArrayList<>();

    for (Donation donation : donations) {
      historyList.add(
          new HistoryItem(
              "donation",
              donation.getAmount(),
              donation.getDate(),
              donation.getDonor() != null ? donation.getDonor().getFullName() : "N/A",
              donation.getDonor() != null ? donation.getDonor().getEmail() : "N/A",
              null,
              null,
              null,
              donation.getPayment() != null ? donation.getPayment().getStatus() : "N/A",
              "Orange Money"));
    }

    for (Help help : helps) {
      historyList.add(
          new HistoryItem(
              "help",
              help.getAmount(),
              help.getDate(),
              null,
              null,
              help.getDescription(),
              help.getBeneficiary() != null ? help.getBeneficiary().getFullName() : "N/A",
              help.getBeneficiary() != null ? help.getBeneficiary().getEmail() : "N/A",
              null,
              null));
    }

    historyList.sort(Comparator.comparing(HistoryItem::getDate).reversed());

    model.addAttribute("historyList", historyList);
    model.addAttribute("donationForm", new DonationForm());

    return "index";
  }

  @PostMapping("/donations")
  public String createDonation(@ModelAttribute DonationForm donationForm) {
    donationService.createDonation(donationForm);
    return "redirect:/";
  }
}
