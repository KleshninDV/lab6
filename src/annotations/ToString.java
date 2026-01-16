package annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для управления строковым представлением объекта.
 * Цель: ТИП или ПОЛЕ.
 * Доступна: Runtime.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD})
public @interface ToString {
    /**
     * Режим включения поля в строку.
     * @return Mode (YES/NO). По умолчанию YES.
     */
    Mode value() default Mode.YES;
}