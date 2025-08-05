package com.ol1veirx.QRCodeGenerate.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.ol1veirx.QRCodeGenerate.dto.QRCodeRequest;
import com.ol1veirx.QRCodeGenerate.exception.QRCodeGenerationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class QRCodeService {

    public byte[] generateQRCode(QRCodeRequest request) {
        try {
            log.info("Gerando QR Code para texto: {}", request.getText().substring(0, Math.min(50, request.getText().length())));

            QRCodeWriter qrCodeWriter = new QRCodeWriter();

            // Configurações do QR Code
            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            hints.put(EncodeHintType.MARGIN, 1);

            // Gerar matrix do QR Code
            BitMatrix bitMatrix = qrCodeWriter.encode(
                request.getText(),
                BarcodeFormat.QR_CODE,
                request.getWidth(),
                request.getHeight(),
                hints
            );

            // Converter para bytes
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);

            log.info("QR Code gerado com sucesso - Tamanho: {}x{}", request.getWidth(), request.getHeight());
            return outputStream.toByteArray();

        } catch (WriterException | IOException e) {
            log.error("Erro ao gerar QR Code: {}", e.getMessage(), e);
            throw new QRCodeGenerationException("Erro ao gerar QR Code: " + e.getMessage(), e);
        }
    }
}
