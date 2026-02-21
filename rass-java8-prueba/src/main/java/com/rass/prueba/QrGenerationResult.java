package com.rass.prueba;

import com.google.zxing.common.BitMatrix;

public final class QrGenerationResult {

    private final String asciiRepresentation;

    private QrGenerationResult(String asciiRepresentation) {
        this.asciiRepresentation = asciiRepresentation;
    }

    public static QrGenerationResult from(BitMatrix matrix) {
        StringBuilder builder = new StringBuilder();
        int width = matrix.getWidth();
        int height = matrix.getHeight();

        String black = "██";
        String white = "  ";

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                builder.append(matrix.get(x, y) ? black : white);
            }
            builder.append(System.lineSeparator());
        }

        return new QrGenerationResult(builder.toString());
    }

    public String asciiRepresentation() {
        return asciiRepresentation;
    }
}
