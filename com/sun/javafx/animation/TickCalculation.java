package com.sun.javafx.animation;

// Декомпилировано с демаппингом из: com/sun/javafx/animation/TickCalculation.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class TickCalculation {

    // ========== ПОЛЯ ==========
    public static final int TICKS_PER_SECOND = 6000;
    private static final double TICKS_PER_MILLI = 6.0;
    private static final double TICKS_PER_NANO = 6.0E-6;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private TickCalculation() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long add(long arg0, long arg1) {
        // Байткод инструкций: 55
        // Числовые константы: 9223372036854775807, 9223372036854775807, 9223372036854775807, -9223372036854775808, 9223372036854775807
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.Math.max и другие...
        // Доступ к полям: com.sun.javafx.animation.TickCalculation.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long sub(long arg0, long arg1) {
        // Байткод инструкций: 55
        // Числовые константы: 9223372036854775807, -9223372036854775808, 9223372036854775807, 9223372036854775807, 9223372036854775807
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.Math.max и другие...
        // Доступ к полям: com.sun.javafx.animation.TickCalculation.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long fromMillis(double arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 6.0
        // Вызовы методов: java.lang.Math.round
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long fromNano(long arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 6.0E-6
        // Вызовы методов: java.lang.Math.round
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long fromDuration(javafx.util.Duration arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.util.Duration.toMillis, com.sun.javafx.animation.TickCalculation.fromMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long fromDuration(javafx.util.Duration arg0, double arg1) {
        // Байткод инструкций: 9
        // Числовые константы: 6.0
        // Вызовы методов: javafx.util.Duration.toMillis, java.lang.Math.abs, java.lang.Math.round
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static javafx.util.Duration toDuration(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.animation.TickCalculation.toMillis, javafx.util.Duration.millis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double toMillis(long arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 6.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
