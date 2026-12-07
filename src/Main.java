import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {
        // --- Настройки варианта 11 ---
        String inputFile = "data/v11/emails.txt";
        String outputFile = "output.txt";
        String targetDir = ".";
        String extension = ".txt";

        Path src = Paths.get(inputFile);
        Path dst = Paths.get("data/v11/emails_copy.txt");

        // --- 1. Копирование файла ---
        System.out.println("=== 1. Копирование файла ===");
        FileUtils.copyFile(src, dst);

        // --- 2. Статистика ---
        System.out.println("\n=== 2. Статистика исходного файла ===");
        new StatisticsService().printStatistics(inputFile);

        // --- 3. Фильтрация по правилу варианта 11 ---
        System.out.println("\n=== 3. Фильтрация строк ===");
        Predicate<String> emailRule = line -> line.contains("@") && line.contains(".");
        new FilterService(emailRule).filterAndWrite(inputFile, outputFile);

        // --- 4. Обход каталога ---
        System.out.println("\n=== 4. Обход каталога ===");
        new DirectoryWalker().listFilesByExtension(targetDir, extension);
    }
}
