package models;

import annotations.Mode;
import annotations.ToString;

/**
 * Класс для демонстрации аннотации @ToString.
 */
@ToString
public class ToStringExample {
    @ToString(Mode.YES)
    private String name;

    @ToString(Mode.NO)
    private String password;

    private int age;

    public ToStringExample(String name, String password, int age) {
        this.name = name;
        this.password = password;
        this.age = age;
    }
}