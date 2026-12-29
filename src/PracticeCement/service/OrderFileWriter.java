package PracticeCement.service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;

public class OrderFileWriter {

    public void write(Map<String, BigDecimal> totals, Path outputPath) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(outputPath)) {
            for (Map.Entry<String, BigDecimal> entry : totals.entrySet()) {
                BigDecimal value = entry.getValue().setScale(2, RoundingMode.HALF_UP);
                String line = String.format(Locale.US, "%s - %s", entry.getKey(), value);
                writer.write(line);
                writer.newLine();
            }
        }
    }
}