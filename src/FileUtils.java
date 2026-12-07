import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * Утилита для работы с файлами.
 * Пункт 1 задания: копирование с проверкой существования.
 */
public class FileUtils {

    private FileUtils() {
        // утилитарный класс, экземпляры не создаются
    }

    public static void copyFile(Path src, Path dst) {
        if (!Files.exists(src)) {
            System.out.println("Файл-источник не найден: " + src);
            return;
        }
        try {
            if (dst.getParent() != null) {
                Files.createDirectories(dst.getParent());
            }
            Files.copy(src, dst, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Файл успешно скопирован: " + dst);
        } catch (IOException e) {
            System.out.println("Ошибка копирования: " + e.getMessage());
        }
    }
}