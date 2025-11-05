package org.example;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Date;

public class CreateFile {
    private static final File FILE = new File("me.txt");

    public static void run() throws IOException {
        System.out.println("=== Задание 1 ===");


        try (OutputStream fos = new FileOutputStream(FILE);
             Writer w = new OutputStreamWriter(fos, StandardCharsets.UTF_8);
             BufferedWriter bw = new BufferedWriter(w)) {
            bw.write("ФИО: Парис Артем Вадимович");
            bw.newLine();
            bw.write("Группа: Т-318");
            bw.newLine();
            bw.write("Дата рождения: 30.01.2006");
            bw.newLine();
            bw.write("Трудоустройство: Безработный");
            bw.newLine();
        }

        // 2) Выводим свойства файла в стиле примеров из методички
        System.out.println("Имя: " + FILE.getName());
        System.out.println("Путь: " + FILE.getPath());
        System.out.println("Абс. путь: " + FILE.getAbsolutePath());
        System.out.println("Родитель: " + FILE.getParent());
        System.out.println("Существует: " + FILE.exists());
        System.out.println("Размер, байт: " + FILE.length());
        System.out.println("Последняя модификация: " + new Date(FILE.lastModified()));
        System.out.println((FILE.canRead() ? "Можно читать" : "Нельзя читать"));
        System.out.println((FILE.canWrite() ? "Можно писать" : "Нельзя писать"));
        System.out.println("Это каталог: " + FILE.isDirectory());
        System.out.println("Это обычный файл: " + FILE.isFile());

        // 3) Читаем и печатаем содержимое (InputStreamReader + буфер)
        System.out.println("\nСодержимое файла:");
        try (InputStream fis = new FileInputStream(FILE);
             Reader r = new InputStreamReader(fis, StandardCharsets.UTF_8);
             BufferedReader br = new BufferedReader(r)) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
        System.out.println();
    }
}
