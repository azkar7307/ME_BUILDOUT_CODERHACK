package com.crio.coderhack.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class DemoController {
  @GetMapping("/test")
  public String testLog() {
    log.debug("DEBUG log");
    log.info("INFO log");
    log.warn("WARN log");
    log.error("ERROR log");
    return "Logging test!";
  }
}
