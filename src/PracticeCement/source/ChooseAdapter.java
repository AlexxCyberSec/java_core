package PracticeCement.source;

import java.nio.file.Path;

public class ChooseAdapter {
    public OrderSource choose(String filePath) {
        String fileName = Path.of(filePath).getFileName().toString();
        if (fileName.endsWith(".txt")) {
            return new TxtAdapter();
        } else if (!fileName.contains(".")) {
            return new AdapterWithoutExpansion();
        } else {
            throw new IllegalArgumentException("Невалидный формат " + filePath);
        }
    }
}
