package PracticeCement;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;

public class OrderFileWriter {

    public void write(Map<String, Double> totals, Path outputPath) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(outputPath)) {
            for (Map.Entry<String, Double> entry : totals.entrySet()) {
                String line = String.format(Locale.US, "%s - %.2f", entry.getKey(), entry.getValue());
                writer.write(line);
                writer.newLine();
            }
        }
    }
}