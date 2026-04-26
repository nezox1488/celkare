package com.sun.marlin.stats;

// Декомпилировано с демаппингом из: com/sun/marlin/stats/Histogram.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Histogram extends com.sun.marlin.stats.StatLong {

    // ========== ПОЛЯ ==========
    static final int BUCKET = 2;
    static final int MAX = 20;
    static final int LAST = 19;
    static final int[] STEPS;
    private final com.sun.marlin.stats.StatLong[] stats;

    // ========== МЕТОДЫ ==========

    static int bucket(int arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: com.sun.marlin.stats.Histogram.STEPS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public Histogram(java.lang.String arg0) {
        // Байткод инструкций: 53
        // Строковые константы: "%5s .. %5s", "~"
        // Вызовы методов: com.sun.marlin.stats.StatLong.<init>, java.lang.Integer.valueOf, java.lang.String.format и другие...
        // Доступ к полям: com.sun.marlin.stats.Histogram.stats, com.sun.marlin.stats.Histogram.STEPS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.marlin.stats.StatLong.reset
        // Доступ к полям: com.sun.marlin.stats.Histogram.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.marlin.stats.StatLong.add, com.sun.marlin.stats.Histogram.bucket
        // Доступ к полям: com.sun.marlin.stats.Histogram.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.stats.Histogram.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 44
        // Строковые константы: " { ", "\n        ", " }"
        // Вызовы методов: java.lang.StringBuilder.<init>, com.sun.marlin.stats.StatLong.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.sun.marlin.stats.Histogram.stats, com.sun.marlin.stats.StatLong.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
