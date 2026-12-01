package com.kamus.utils;

import com.kamus.dictionary.Dictionary;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class CsvLoader {
    public static void load(String resourcePath, Dictionary dictionary) {
        InputStream is = CsvLoader.class.getResourceAsStream(resourcePath);
        if (is == null) {
            System.err.println("Dataset tidak ditemukan: " + resourcePath);
            return;
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            boolean isHeader = true;
            while ((line = reader.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                if (line.isBlank()) continue;

                String[] parts = line.split(",", 2);
                if (parts.length == 2) {
                    dictionary.addPair(parts[0].trim(), parts[1].trim());
                }
            }
        } catch (Exception e) {
            System.err.println("Gagal memuat CSV: " + e.getMessage());
        }
    }
}
