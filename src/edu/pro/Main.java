package edu.pro;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {

        LocalDateTime start = LocalDateTime.now();

        Map<String, Integer> frequencyMap = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader("src/edu/pro/txt/harry.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String cleaned = line.replaceAll("[^A-Za-z ]", " ")
                        .toLowerCase(Locale.ROOT);
                String[] words = cleaned.split("\\s+");

                for (String word : words) {
                    if (!word.isEmpty()) {
                        frequencyMap.merge(word, 1, Integer::sum);
                    }
                }
            }
        }

        frequencyMap.entrySet().stream()
                .map(entry -> new Word(entry.getKey(), entry.getValue()))
                .sorted(Comparator.comparingInt(Word::getFreq).reversed())
                .limit(10)
                .forEach(System.out::println);

        LocalDateTime finish = LocalDateTime.now();
        System.out.println("------");
        System.out.println("Time: " + ChronoUnit.MILLIS.between(start, finish) + " ms");

        Runtime runtime = Runtime.getRuntime();
        long usedMemory = (runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024);
        System.out.println("Memory used: ~" + usedMemory + " MB");

    }
}
