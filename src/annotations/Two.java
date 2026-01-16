package annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация с двумя обязательными параметрами.
 * Цель: ТИП.
 * Доступна: Runtime.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Two {
    /**
     * Строковое свойство.
     * @return String.
     */
    String first();

    /**
     * Числовое свойство.
     * @return int.
     */
    int second();
}