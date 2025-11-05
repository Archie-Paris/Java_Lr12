package org.example;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class AvgTemp {
    private static final File FILE = new File("temps.txt");
    private static final int COUNT = 5;

    public static void run() throws IOException {
        System.out.println("=== Задание 2 ===");

        List<Double> vals = new ArrayList<>(COUNT);
        try (Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8)) {
            System.out.println("Введите " + COUNT + " вещественных температур (через Enter):");
            while (vals.size() < COUNT) {
                String token = sc.nextLine().trim().replace(',', '.');
                try {
                    vals.add(Double.parseDouble(token));
                } catch (NumberFormatException e) {
                    System.out.println("Не число, попробуйте ещё раз:");
                }
            }
        }

        try (OutputStream fos = new FileOutputStream(FILE);
             Writer w = new OutputStreamWriter(fos, StandardCharsets.UTF_8);
             BufferedWriter bw = new BufferedWriter(w)) {
            for (double v : vals) {
                bw.write(Double.toString(v));
                bw.newLine();
            }
        }

        double sum = 0.0;
        int n = 0;
        try (InputStream fis = new FileInputStream(FILE);
             Reader r = new InputStreamReader(fis, StandardCharsets.UTF_8);
             BufferedReader br = new BufferedReader(r)) {
            String s;
            while ((s = br.readLine()) != null) {
                if (s.isBlank()) continue;
                try {
                    sum += Double.parseDouble(s.trim().replace(',', '.'));
                    n++;
                } catch (NumberFormatException ignored) {
                }
            }
        }

        if (n == 0) {
            System.out.println("В файле нет корректных чисел.");
        } else {
            double avg = sum / n;
            System.out.printf(Locale.US, "Средняя температура по %d значениям: %.3f%n", n, avg);
        }
        System.out.println();
    }
}
