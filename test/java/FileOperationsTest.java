import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.*;

class FileOperationsTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        outContent.reset();
    }

    private Path createTestFile(String fileName, String content) throws IOException {
        Path file = tempDir.resolve(fileName);
        Files.write(file, content.getBytes(StandardCharsets.UTF_8));
        return file;
    }

    private String getConsoleOutput() {
        return new String(outContent.toByteArray(), StandardCharsets.UTF_8);
    }

    // ТЕСТ 1: Успешное копирование файла
    @Test
    void testCopyFileSuccess() throws IOException {
        Path src = createTestFile("source.txt", "Тестовые данные");
        Path dst = tempDir.resolve("destination.txt");
        FileUtils.copyFile(src, dst);
        assertTrue(Files.exists(dst));
        assertTrue(getConsoleOutput().contains("Файл успешно скопирован"));
    }

    // ТЕСТ 2: Копирование несуществующего файла
    @Test
    void testCopyFileNotFound() {
        Path src = tempDir.resolve("no_such_file.txt");
        Path dst = tempDir.resolve("destination.txt");
        FileUtils.copyFile(src, dst);
        assertFalse(Files.exists(dst));
        assertTrue(getConsoleOutput().contains("Файл-источник не найден"));
    }

    // ТЕСТ 3: Подсчёт статистики
    @Test
    void testPrintStatistics() throws IOException {
        String content = "Hello world\nJava is cool\nGoodbye"; // 3 строки, 6 слов, 30 символов
        Path file = createTestFile("stats.txt", content);
        new StatisticsService().printStatistics(file.toString());
        String output = getConsoleOutput();
        assertTrue(output.contains("Строк: 3"));
        assertTrue(output.contains("Слов: 6"));
        assertTrue(output.contains("Символов: 30"));
    }

    // ТЕСТ 4: Фильтрация строк (правило варианта 11)
    @Test
    void testFilterService() throws IOException {
        String content = "test@mail.ru\ninvalid_email\nuser@site.com\njust_text";
        Path input = createTestFile("input.txt", content);
        Path output = tempDir.resolve("output.txt");
        Predicate<String> rule = line -> line.contains("@") && line.contains(".");
        new FilterService(rule).filterAndWrite(input.toString(), output.toString());
        assertTrue(Files.exists(output));
        List<String> lines = Files.readAllLines(output);
        assertEquals(2, lines.size());
        assertEquals("test@mail.ru", lines.get(0));
        assertEquals("user@site.com", lines.get(1));
    }

    // ТЕСТ 5: Обход каталога (нерекурсивный)
    @Test
    void testDirectoryWalker() throws IOException {
        Path testDir = Files.createDirectory(tempDir.resolve("testDir"));
        Files.write(testDir.resolve("file1.txt"), "data".getBytes());
        Files.write(testDir.resolve("file2.txt"), "data".getBytes());
        Files.write(testDir.resolve("file3.md"), "data".getBytes());

        Path subDir = Files.createDirectory(testDir.resolve("sub"));
        Files.write(subDir.resolve("nested.txt"), "data".getBytes());

        new DirectoryWalker().listFilesByExtension(testDir.toString(), ".txt");
        String output = getConsoleOutput();
        assertTrue(output.contains("file1.txt"));
        assertTrue(output.contains("file2.txt"));
        assertFalse(output.contains("file3.md"));
        assertFalse(output.contains("nested.txt")); // нерекурсивно
    }
}
