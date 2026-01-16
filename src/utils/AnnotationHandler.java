package utils;

import annotations.*;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Утилитарный класс для обработки аннотаций через Reflection API.
 */
public class AnnotationHandler {

    /**
     * Задание 1.1: Находит и вызывает методы с аннотацией @Invoke.
     *
     * @param obj Объект для сканирования.
     */
    public static void processInvoke(Object obj) {
        System.out.println("Обработка @Invoke для класса: " + obj.getClass().getSimpleName());
        Method[] methods = obj.getClass().getDeclaredMethods();
        for (Method method : methods) {
            if (method.isAnnotationPresent(Invoke.class)) {
                try {
                    System.out.println("Вызов метода: " + method.getName());
                    method.invoke(obj);
                } catch (Exception e) {
                    System.err.println("Ошибка вызова метода: " + e.getMessage());
                }
            }
        }
    }

    /**
     * Задание 1.2: Выводит имя класса, указанного в @Default.
     *
     * @param clazz Класс для сканирования.
     */
    public static void processDefault(Class<?> clazz) {
        if (clazz.isAnnotationPresent(Default.class)) {
            Default annotation = clazz.getAnnotation(Default.class);
            System.out.println("Значение @Default в классе " + clazz.getSimpleName() + ": " + annotation.value().getName());
        } else {
            System.out.println("Аннотация @Default не найдена.");
        }
    }

    /**
     * Задание 1.3: Формирует строку объекта, учитывая @ToString(YES/NO).
     *
     * @param obj Объект для преобразования.
     * @return Строковое представление объекта.
     */
    public static String processToString(Object obj) {
        Class<?> clazz = obj.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(clazz.getSimpleName()).append("{");

        // Проверяем, помечен ли сам класс аннотацией (не обязательно по условию задачи, но логично)
        boolean isClassAnnotated = clazz.isAnnotationPresent(ToString.class);

        Field[] fields = clazz.getDeclaredFields();
        boolean first = true;

        for (Field field : fields) {
            field.setAccessible(true);
            boolean include = true;

            // Логика: если поле помечено @ToString, смотрим на Value.
            // Если поле НЕ помечено, но класс помечен @ToString, включаем поле (default behavior).
            if (field.isAnnotationPresent(ToString.class)) {
                ToString annotation = field.getAnnotation(ToString.class);
                if (annotation.value() == Mode.NO) {
                    include = false;
                }
            } else if (!isClassAnnotated) {
                // Если ни класс, ни поле не помечены - обычно toString не включает их в "спец" режим,
                // но для задачи предположим, что включаем только если класс помечен или поле явно YES.
                // Здесь для простоты: если поле без аннотации и класс без аннотации -> пропускаем.
                // Но в примере модели класс помечен.
                include = false;
            }

            if (include) {
                if (!first) {
                    sb.append(", ");
                }
                try {
                    sb.append(field.getName()).append("='").append(field.get(obj)).append("'");
                    first = false;
                } catch (IllegalAccessException e) {
                    sb.append(field.getName()).append("=ERROR");
                }
            }
        }
        sb.append("}");
        return sb.toString();
    }

    /**
     * Задание 1.4: Выводит классы из @Validate или бросает исключение, если пусто.
     *
     * @param clazz Класс для проверки.
     * @return Список найденных классов (для тестирования).
     * @throws IllegalArgumentException если массив классов пуст.
     */
    public static List<Class<?>> processValidate(Class<?> clazz) {
        if (clazz.isAnnotationPresent(Validate.class)) {
            Validate annotation = clazz.getAnnotation(Validate.class);
            Class<?>[] classes = annotation.value();

            if (classes.length == 0) {
                throw new IllegalArgumentException("Список типов для валидации пуст!");
            }

            System.out.println("Классы в @Validate для " + clazz.getSimpleName() + ":");
            for (Class<?> c : classes) {
                System.out.println(" - " + c.getName());
            }
            return Arrays.asList(classes);
        } else {
            System.out.println("Аннотация @Validate не найдена.");
            return new ArrayList<>();
        }
    }

    /**
     * Задание 1.5: Считывает и выводит first и second из @Two.
     *
     * @param clazz Класс для проверки.
     */
    public static void processTwo(Class<?> clazz) {
        if (clazz.isAnnotationPresent(Two.class)) {
            Two annotation = clazz.getAnnotation(Two.class);
            System.out.println("Значения @Two для " + clazz.getSimpleName() + ":");
            System.out.println(" First (String): " + annotation.first());
            System.out.println(" Second (int): " + annotation.second());
        } else {
            System.out.println("Аннотация @Two не найдена.");
        }
    }

    /**
     * Задание 1.6: Выводит кешируемые области из @Cache.
     *
     * @param clazz Класс для проверки.
     */
    public static void processCache(Class<?> clazz) {
        if (clazz.isAnnotationPresent(Cache.class)) {
            Cache annotation = clazz.getAnnotation(Cache.class);
            String[] caches = annotation.value();

            if (caches.length == 0) {
                System.out.println("Список кешируемых областей для " + clazz.getSimpleName() + " пуст.");
            } else {
                System.out.println("Кешируемые области для " + clazz.getSimpleName() + ":");
                for (String cache : caches) {
                    System.out.println(" - " + cache);
                }
            }
        } else {
            System.out.println("Аннотация @Cache не найдена.");
        }
    }
}