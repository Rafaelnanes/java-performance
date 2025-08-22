package com.example.demo.web;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/")
public class MyController {

  @GetMapping
  public String hello() throws InterruptedException {
    log.info("Thread: {}", Thread.currentThread().getName());
    double result = 2;
    while (result > 0.1) {
      result = Math.sqrt(Math.random());
    }
    return "hello";
  }

}
