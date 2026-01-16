package models;

import annotations.Validate;

/**
 * Класс для демонстрации @Validate с пустым массивом (для теста ошибки).
 */
@Validate(value = {})
public class ValidateErrorExample {
}