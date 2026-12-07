package utils;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class CSVUtils {
    private CSVUtils() {
    }

    public static Object[][] readCSV(String resourcePath) throws IOException, CsvValidationException {
        String normalizedPath = normalizeResourcePath(resourcePath);
        InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(normalizedPath);
        if (input == null) {
            throw new IOException("CSV resource was not found on the classpath: " + normalizedPath);
        }

        try (CSVReader reader = new CSVReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
            String[] header = reader.readNext();
            if (header == null || header.length == 0) {
                throw new IOException("CSV resource has no header row: " + normalizedPath);
            }

            List<Object[]> rows = new ArrayList<>();
            String[] row;
            int rowNumber = 1;
            while ((row = reader.readNext()) != null) {
                rowNumber++;
                if (row.length != header.length) {
                    throw new IOException("Expected " + header.length + " columns but found " + row.length
                            + " in " + normalizedPath + " at row " + rowNumber + ".");
                }
                rows.add(row);
            }
            return rows.toArray(Object[][]::new);
        }
    }

    private static String normalizeResourcePath(String resourcePath) {
        if (resourcePath == null || resourcePath.isBlank()) {
            throw new IllegalArgumentException("CSV resource path must not be blank.");
        }
        String normalizedPath = resourcePath.replace('\\', '/');
        if (normalizedPath.startsWith("src/test/resources/")) {
            normalizedPath = normalizedPath.substring("src/test/resources/".length());
        }
        while (normalizedPath.startsWith("/")) {
            normalizedPath = normalizedPath.substring(1);
        }
        return normalizedPath;
    }
}
