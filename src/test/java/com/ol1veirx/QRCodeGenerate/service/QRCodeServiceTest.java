package com.ol1veirx.QRCodeGenerate.service;

import com.ol1veirx.QRCodeGenerate.dto.QRCodeRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class QRCodeServiceTest {

    @Autowired
    private QRCodeService qrCodeService;

    @Test
    void testGenerateQRCode_Success() {
        // Arrange
        QRCodeRequest request = new QRCodeRequest();
        request.setText("Teste QR Code");
        request.setWidth(300);
        request.setHeight(300);

        // Act
        byte[] result = qrCodeService.generateQRCode(request);

        // Assert
        assertNotNull(result);
        assertTrue(result.length > 0);
    }

    @Test
    void testGenerateQRCode_WithSpecialCharacters() {
        // Arrange
        QRCodeRequest request = new QRCodeRequest();
        request.setText("Teste com acentuação: áéíóú çñü 🚀");
        request.setWidth(250);
        request.setHeight(250);

        // Act
        byte[] result = qrCodeService.generateQRCode(request);

        // Assert
        assertNotNull(result);
        assertTrue(result.length > 0);
    }

    @Test
    void testGenerateQRCode_LargeText() {
        // Arrange
        QRCodeRequest request = new QRCodeRequest();
        request.setText("A".repeat(1000)); // Texto grande
        request.setWidth(400);
        request.setHeight(400);

        // Act
        byte[] result = qrCodeService.generateQRCode(request);

        // Assert
        assertNotNull(result);
        assertTrue(result.length > 0);
    }
}
