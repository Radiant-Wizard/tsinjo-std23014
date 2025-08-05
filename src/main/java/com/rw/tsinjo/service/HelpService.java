package com.rw.tsinjo.service;

import com.rw.tsinjo.model.Help;
import com.rw.tsinjo.repository.HelpRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HelpService {
  private final HelpRepository helpRepository;

  public List<Help> getAllHelps() {
    return helpRepository.findAll();
  }
}
