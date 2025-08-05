package com.ol1veirx.QRCodeGenerate.controller;

import com.ol1veirx.QRCodeGenerate.dto.QRCodeRequest;
import com.ol1veirx.QRCodeGenerate.service.QRCodeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/qrcode")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class QRCodeController {

    private final QRCodeService qrCodeService;

    @PostMapping("/generate")
    public ResponseEntity<byte[]> generateQRCode(@Valid @RequestBody QRCodeRequest request) {
        log.info("Recebida solicitação para gerar QR Code");

        byte[] qrCodeImage = qrCodeService.generateQRCode(request);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_PNG);
        headers.setContentDispositionFormData("attachment", request.getTitleQrCode());
        headers.setContentLength(qrCodeImage.length);

        return new ResponseEntity<>(qrCodeImage, headers, HttpStatus.OK);
    }

    @GetMapping("/generate")
    public ResponseEntity<byte[]> generateQRCodeByParams(
            @RequestParam String text,
            @RequestParam(defaultValue = "300") Integer width,
            @RequestParam(defaultValue = "300") Integer height) {

        log.info("Recebida solicitação GET para gerar QR Code");

        QRCodeRequest request = new QRCodeRequest();
        request.setText(text);
        request.setWidth(width);
        request.setHeight(height);

        byte[] qrCodeImage = qrCodeService.generateQRCode(request);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_PNG);
        headers.setContentLength(qrCodeImage.length);

        return new ResponseEntity<>(qrCodeImage, headers, HttpStatus.OK);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("QR Code Generator está funcionando!");
    }
}
