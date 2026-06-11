package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.InputStream;
import java.util.Properties;
import java.util.Scanner;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Программа запущена.");
        String input = readInput();
        String result = StringProcessor.process(input);
        logger.info("Результат обработки строки: {}", result);
        readBuildPassport();
        logger.info("Программа завершена.");
    }

    private static String readInput() {
        System.out.println("Привет! Введите строку для обработки:");
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextLine()) return scanner.nextLine();
        }
        System.out.println("Ввод недоступен, использую тестовую строку: 'hello world'");
        return "hello world";
    }

    private static void readBuildPassport() {
        try (InputStream is = Main.class.getClassLoader().getResourceAsStream("build-passport.properties")) {
            if (is == null) {
                logger.warn("Файл build-passport.properties не найден");
                return;
            }
            Properties props = new Properties();
            props.load(is);
            logger.info("=== Паспорт сборки ===");
            props.forEach((key, value) -> logger.info("{} = {}", key, value));
        } catch (Exception e) {
            logger.error("Ошибка чтения паспорта сборки: {}", e.getMessage());
        }
    }
}
