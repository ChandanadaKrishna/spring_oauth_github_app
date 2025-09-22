package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class resource1 {
	@GetMapping("/")
  public String welcome() {
	  return "good morning";
  }
}
