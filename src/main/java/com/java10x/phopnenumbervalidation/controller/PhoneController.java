package com.java10x.phopnenumbervalidation.controller;

import com.java10x.phopnenumbervalidation.model.PhoneNumber;
import com.java10x.phopnenumbervalidation.service.PhoneNumberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;


@RestController
@RequestMapping("/numero")
public class PhoneController {
    private final PhoneNumberService phoneNumberService;

    public PhoneController(PhoneNumberService phoneNumberService) {
        this.phoneNumberService = phoneNumberService;
    }

    @GetMapping("/validar")
    public ResponseEntity<PhoneNumber> AnalisaNumero(@RequestParam String numero) throws IOException, InterruptedException {
        PhoneNumber phone = phoneNumberService.validar(numero);
        return ResponseEntity.ok(phone);
    }

}
