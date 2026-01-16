package models;

import annotations.Cache;

/**
 * Класс для демонстрации аннотации @Cache (заполненный).
 */
@Cache(value = {"UserCache", "ProductCache"})
public class CacheExample {
}