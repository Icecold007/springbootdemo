package com.trial.demo;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SoftwareEngineerServices {

  private final SoftwareEngineerRepository softwareEngineerRepository;

  public SoftwareEngineerServices(
    SoftwareEngineerRepository softwareEngineerRepository
  ) {
    this.softwareEngineerRepository = softwareEngineerRepository;
  }

  public List<SoftwareEngineer> getSoftwareEngineers() {
    return softwareEngineerRepository.findAll();
  }

  public void insertSoftwareEngineer(SoftwareEngineer softwareEngineer) {
    softwareEngineerRepository.save(softwareEngineer);
  }
}
