package com.sun.marlin.stats;

// Декомпилировано с демаппингом из: com/sun/marlin/stats/StatLong.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class StatLong {

    // ========== ПОЛЯ ==========
    public final java.lang.String name;
    public long count;
    public long sum;
    public long min;
    public long max;

    // ========== МЕТОДЫ ==========

    public StatLong(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 2147483647, -2147483648
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.marlin.stats.StatLong.count, com.sun.marlin.stats.StatLong.sum, com.sun.marlin.stats.StatLong.min, com.sun.marlin.stats.StatLong.max, com.sun.marlin.stats.StatLong.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 13
        // Числовые константы: 2147483647, -2147483648
        // Доступ к полям: com.sun.marlin.stats.StatLong.count, com.sun.marlin.stats.StatLong.sum, com.sun.marlin.stats.StatLong.min, com.sun.marlin.stats.StatLong.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0) {
        // Байткод инструкций: 36
        // Доступ к полям: com.sun.marlin.stats.StatLong.count, com.sun.marlin.stats.StatLong.sum, com.sun.marlin.stats.StatLong.min, com.sun.marlin.stats.StatLong.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0) {
        // Байткод инструкций: 31
        // Доступ к полям: com.sun.marlin.stats.StatLong.count, com.sun.marlin.stats.StatLong.sum, com.sun.marlin.stats.StatLong.min, com.sun.marlin.stats.StatLong.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.StringBuilder.<init>, com.sun.marlin.stats.StatLong.toString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.StringBuilder toString(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "] sum: ", " avg: ", " [" и еще 2
        // Вызовы методов: java.lang.StringBuilder.append, com.sun.marlin.stats.StatLong.trimTo3Digits
        // Доступ к полям: com.sun.marlin.stats.StatLong.name, com.sun.marlin.stats.StatLong.count, com.sun.marlin.stats.StatLong.sum, com.sun.marlin.stats.StatLong.min, com.sun.marlin.stats.StatLong.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double trimTo3Digits(double arg0) {
        // Байткод инструкций: 8
        // Числовые константы: 1000.0, 1000.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
