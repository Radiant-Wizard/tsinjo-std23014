package com.rw.tsinjo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "vola-client", url = "${vola.api.url}")
public interface VolaClient {
  @PostMapping("/payment")
  VolaPayment createPayment(
      @RequestParam("apiKey") String apiKey,
      @RequestParam("payerEmail") String payerEmail,
      @RequestParam("pspType") String pspType,
      @RequestParam("pspPaymentId") String pspPaymentId
  );

  @GetMapping("/payment")
  VolaPayment getPayment(
      @RequestParam("apiKey") String apiKey,
      @RequestParam("payerEmail") String payerEmail,
      @RequestParam("pspType") String pspType,
      @RequestParam("pspPaymentId") String pspPaymentId
  );
}
