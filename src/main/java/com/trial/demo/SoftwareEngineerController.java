package com.trial.demo;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/software-engineers")
public class SoftwareEngineerController {

  private final SoftwareEngineerServices softwareEngineerService;

  public SoftwareEngineerController(
    SoftwareEngineerServices softwareEngineerService
  ) {
    this.softwareEngineerService = softwareEngineerService;
  }

  @GetMapping
  public List<SoftwareEngineer> getEngineers() {
    return softwareEngineerService.getSoftwareEngineers();
  }

  @PostMapping
  public void addNewSoftwareEngineer(
    @RequestBody SoftwareEngineer softwareEngineer
  ) {
    softwareEngineerService.insertSoftwareEngineer(softwareEngineer);
  }
}
