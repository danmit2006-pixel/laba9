import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.function.Predicate;

/**
 * Пункт 3 задания: фильтрация строк по правилу варианта.
 * Правило варианта 11: строка содержит '@' и '.'.
 */
public class FilterService {

    private final Predicate<String> rule;

    public FilterService(Predicate<String> rule) {
        this.rule = rule;
    }

    public void filterAndWrite(String inputFile, String outputFile) {
        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {

            String line;
            int filteredCount = 0;
            while ((line = br.readLine()) != null) {
                if (rule.test(line)) {
                    bw.write(line);
                    bw.newLine();
                    filteredCount++;
                }
            }
            System.out.println("Отфильтровано и записано строк: " + filteredCount);
        } catch (IOException e) {
            System.out.println("Ошибка при фильтрации: " + e.getMessage());
        }
    }
}
