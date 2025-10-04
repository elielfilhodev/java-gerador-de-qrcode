package com.example.qrcode.generator.controller;

import com.example.qrcode.generator.dto.qrcode.QrCodeGenerateRequest;
import com.example.qrcode.generator.dto.qrcode.QrCodeGeneratorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/qrcode")

public class QrCodeController {
    @PostMapping
    public ResponseEntity<QrCodeGeneratorResponse> generate(@RequestBody QrCodeGenerateRequest request){
        return null;
    }
}
