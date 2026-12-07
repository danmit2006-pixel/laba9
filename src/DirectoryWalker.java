import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Пункт 4 задания: обход каталога (нерекурсивно).
 */
public class DirectoryWalker {

    public void listFilesByExtension(String dirPath, String extension) {
        try (Stream<Path> stream = Files.list(Paths.get(dirPath))) {
            List<Path> files = stream
                    .filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(extension))
                    .collect(Collectors.toList());

            if (files.isEmpty()) {
                System.out.println("Файлы с расширением " + extension + " не найдены.");
            } else {
                System.out.println("Найденные файлы (*" + extension + "):");
                files.forEach(p -> System.out.println("  " + p.getFileName()));
            }
        } catch (IOException e) {
            System.out.println("Ошибка обхода каталога: " + e.getMessage());
        }
    }
}
