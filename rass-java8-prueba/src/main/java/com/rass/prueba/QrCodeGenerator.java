package com.rass.prueba;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;

import java.io.IOException;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Map;

public final class QrCodeGenerator {

    public QrGenerationResult generatePng(String payload, int width, int height, Path outputPath) {
        BitMatrix matrix = encode(payload, width, height);
        writePng(matrix, outputPath);
        return QrGenerationResult.from(matrix);
    }

    private BitMatrix encode(String payload, int width, int height) {
        try {
            Map<EncodeHintType, Object> hints = new EnumMap<>(EncodeHintType.class);
            hints.put(EncodeHintType.MARGIN, 1);
            return new QRCodeWriter().encode(payload, BarcodeFormat.QR_CODE, width, height, hints);
        } catch (WriterException e) {
            throw new IllegalStateException("No fue posible generar el QR", e);
        }
    }

    private void writePng(BitMatrix matrix, Path outputPath) {
        try {
            MatrixToImageWriter.writeToPath(matrix, "PNG", outputPath);
        } catch (IOException e) {
            throw new IllegalStateException("No fue posible escribir el archivo PNG del QR", e);
        }
    }
}
