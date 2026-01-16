package models;

import annotations.Validate;

/**
 * Класс для демонстрации аннотации @Validate.
 */
@Validate(value = {String.class, Integer.class})
public class ValidateExample {
}