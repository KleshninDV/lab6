package tests;

import annotations.Mode;
import annotations.ToString;
import annotations.Validate;
import models.ValidateErrorExample;
import models.ValidateExample;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.AnnotationHandler;

import java.util.List;

/**
 * Класс для тестирования функциональности аннотаций.
 * Задание 2.
 */
public class LabTests {

    /**
     * Тестовый класс для проверки @ToString.
     */
    @ToString
    static class TestToStringClass {
        @ToString(Mode.YES)
        String shownField = "ShowMe";

        @ToString(Mode.NO)
        String hiddenField = "HideMe";

        int defaultField = 100; // По умолчанию должно показываться, так как класс @ToString

        String nonAnnotatedField = "DefaultShow"; // Тоже должно показываться
    }

    /**
     * Задание 2.1: Тест аннотации @ToString.
     * Проверяет, что поля с Mode.NO скрыты, а остальные отображаются.
     */
    @Test
    @DisplayName("Проверка генерации строки через @ToString")
    public void testToStringAnnotation() {
        TestToStringClass testObj = new TestToStringClass();
        String result = AnnotationHandler.processToString(testObj);

        // Проверка того, что нужные поля есть
        Assertions.assertTrue(result.contains("shownField='ShowMe'"), "Поле с Mode.YES должно быть");
        Assertions.assertTrue(result.contains("defaultField='100'"), "Поле без аннотации (в аннотированном классе) должно быть");

        // Проверка того, что скрытые поля отсутствуют
        Assertions.assertFalse(result.contains("hiddenField"), "Поле с Mode.NO не должно отображаться");
        Assertions.assertFalse(result.contains("HideMe"), "Значение скрытого поля не должно отображаться");

        // Вывод для наглядности (опционально)
        System.out.println("Result string: " + result);
    }

    /**
     * Задание 2.4: Тест аннотации @Validate.
     * Проверяет корректность извлечения типов и выброс исключения при пустом массиве.
     */
    @Test
    @DisplayName("Проверка механизма валидации @Validate")
    public void testValidateAnnotation() {
        // 1. Проверка корректного извлечения
        List<Class<?>> classes = AnnotationHandler.processValidate(ValidateExample.class);
        Assertions.assertNotNull(classes);
        Assertions.assertEquals(2, classes.size());
        Assertions.assertTrue(classes.contains(String.class));
        Assertions.assertTrue(classes.contains(Integer.class));

        // 2. Проверка выброса исключения IllegalArgumentException при пустом массиве
        // В JUnit 5 используется assertThrows
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            AnnotationHandler.processValidate(ValidateErrorExample.class);
        }, "Должно быть выброшено исключение при пустом списке валидации");
    }
}