import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * Пункт 2 задания: подсчёт статистики входного файла.
 */
public class StatisticsService {

    public void printStatistics(String filePath) {
        try {
            List<String> lines = Files.readAllLines(Paths.get(filePath));
            long linesCount = lines.size();
            long wordsCount = lines.stream()
                    .mapToLong(l -> l.split("\\s+").length)
                    .sum();
            long charsCount = lines.stream()
                    .mapToLong(String::length)
                    .sum();
            System.out.printf("Строк: %d, Слов: %d, Символов: %d%n",
                    linesCount, wordsCount, charsCount);
        } catch (IOException e) {
            System.out.println("Ошибка чтения статистики: " + e.getMessage());
        }
    }
}
