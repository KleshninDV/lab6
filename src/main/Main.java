package main;

import models.*;
import utils.AnnotationHandler;
import java.util.Scanner;

/**
 * Главный класс приложения. Демонстрирует работу всех обработчиков.
 */
public class Main {

    /**
     * Точка входа в программу.
     * @param args Аргументы командной строки.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== ЛАБОРАТОРНАЯ РАБОТА №6. ИНСТРУМЕНТИРОВАНИЕ КОДА ===");

        while (running) {
            printMenu();
            System.out.print("Выберите пункт меню: ");
            String input = scanner.nextLine();

            try {
                int choice = Integer.parseInt(input);
                System.out.println("--------------------------------------------------");
                switch (choice) {
                    case 1:
                        // Демонстрация @Invoke
                        AnnotationHandler.processInvoke(new InvokeExample());
                        break;
                    case 2:
                        // Демонстрация @Default
                        AnnotationHandler.processDefault(DefaultExample.class);
                        break;
                    case 3:
                        // Демонстрация @ToString
                        ToStringExample obj = new ToStringExample("Ivan", "secret123", 25);
                        System.out.println("Результат @ToString: " + AnnotationHandler.processToString(obj));
                        break;
                    case 4:
                        // Демонстрация @Validate
                        try {
                            System.out.println("Тест 1 (Нормальный):");
                            AnnotationHandler.processValidate(ValidateExample.class);
                            System.out.println("\nТест 2 (Ошибка):");
                            AnnotationHandler.processValidate(ValidateErrorExample.class);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Поймано ожидаемое исключение: " + e.getMessage());
                        }
                        break;
                    case 5:
                        // Демонстрация @Two
                        AnnotationHandler.processTwo(TwoExample.class);
                        break;
                    case 6:
                        // Демонстрация @Cache
                        System.out.println("Тест 1 (Заполненный):");
                        AnnotationHandler.processCache(CacheExample.class);
                        System.out.println("\nТест 2 (Пустой):");
                        AnnotationHandler.processCache(CacheEmptyExample.class);
                        break;
                    case 0:
                        running = false;
                        System.out.println("Выход...");
                        break;
                    default:
                        System.out.println("Неверный выбор. Попробуйте снова.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: Введите число.");
            } catch (Exception e) {
                System.out.println("Произошла ошибка: " + e.getMessage());
                e.printStackTrace();
            }
            System.out.println("--------------------------------------------------\n");
        }
        scanner.close();
    }

    /**
     * Вывод меню в консоль.
     */
    private static void printMenu() {
        System.out.println("1. @Invoke (Вызов методов)");
        System.out.println("2. @Default (Тип по умолчанию)");
        System.out.println("3. @ToString (Строковое представление)");
        System.out.println("4. @Validate (Валидация типов)");
        System.out.println("5. @Two (Два свойства)");
        System.out.println("6. @Cache (Кеширование)");
        System.out.println("0. Выход");
    }
}