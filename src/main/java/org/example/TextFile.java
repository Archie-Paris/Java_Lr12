package org.example;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class TextFile {
    private static final File INPUT = new File("text_input.txt");

   /* Создать файл с текстом. Заменить все вхождения заданного слова и
    записать в новый файл.

    */
    private static final String POEM = String.join(System.lineSeparator(),
            "Я помню чудное мгновенье:",
            "Передо мной явилась ты,",
            "Как мимолётное виденье,",
            "Как гений чистой красоты.",
            "",
            "В томленьях грусти безнадежной,",
            "В тревогах шумной суеты,",
            "Звучал мне долго голос нежный",
            "И снились милые черты."
    );

    public static void run() throws IOException {
        System.out.println("Задание 3 (вариант 15)");
        ensureInputFileCreated();

        String oldWord = "мгновенье";
        String newWord = "помидор";

        File out = outPathFor(INPUT);
        replaceAllOccurrences(INPUT, out, oldWord, newWord);

        System.out.println("Заменено слово '" + oldWord + "' на '" + newWord + "'.");
        System.out.println("Результат: " + out.getAbsolutePath());
        System.out.println();
    }

    private static void ensureInputFileCreated() throws IOException {
        try (OutputStream fos = new FileOutputStream(INPUT);
             Writer w = new OutputStreamWriter(fos, StandardCharsets.UTF_8);
             BufferedWriter bw = new BufferedWriter(w)) {
            bw.write(POEM);
            bw.newLine();
        }
        System.out.println("Создан входной файл: " + INPUT.getAbsolutePath());
    }

    private static File outPathFor(File in) {
        String name = in.getName();
        int dot = name.lastIndexOf('.');
        String base = (dot > 0) ? name.substring(0, dot) : name;
        String ext = (dot > 0) ? name.substring(dot) : ".txt";
        return new File(in.getParentFile() == null
                ? (base + "_replaced" + ext)
                : new File(in.getParentFile(), base + "_replaced" + ext).getPath());
    }

    private static void replaceAllOccurrences(File in, File out, String oldWord, String newWord) throws IOException {
        try (InputStream fis = new FileInputStream(in);
             Reader r = new InputStreamReader(fis, StandardCharsets.UTF_8);
             BufferedReader br = new BufferedReader(r);
             OutputStream fos = new FileOutputStream(out);
             Writer w = new OutputStreamWriter(fos, StandardCharsets.UTF_8);
             BufferedWriter bw = new BufferedWriter(w)) {

            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line.replace(oldWord, newWord));
                bw.newLine();
            }
        }
    }
}
