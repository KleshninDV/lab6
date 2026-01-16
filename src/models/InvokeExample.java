package models;

import annotations.Invoke;

/**
 * Класс для демонстрации аннотации @Invoke.
 */
public class InvokeExample {
    @Invoke
    public void methodOne() {
        System.out.println("-> methodOne вызван через @Invoke!");
    }

    public void methodTwo() {
        System.out.println("-> methodTwo не должен быть вызван.");
    }

    @Invoke
    public void methodThree() {
        System.out.println("-> methodThree вызван через @Invoke!");
    }
}