package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/NameAbbreviator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class NameAbbreviator {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.pattern.NameAbbreviator DEFAULT;

    // ========== МЕТОДЫ ==========

    public NameAbbreviator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.NameAbbreviator getAbbreviator(java.lang.String arg0) {
        // Байткод инструкций: 165
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.String.length, java.lang.String.trim, java.lang.String.isEmpty, java.lang.String.charAt, java.lang.String.substring и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.NameAbbreviator.DEFAULT, org.apache.logging.log4j.core.pattern.NameAbbreviator$MaxElementAbbreviator$Strategy.DROP, org.apache.logging.log4j.core.pattern.NameAbbreviator$MaxElementAbbreviator$Strategy.RETAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.pattern.NameAbbreviator getDefaultAbbreviator() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.pattern.NameAbbreviator.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void abbreviate(java.lang.String arg0, java.lang.StringBuilder arg1);

}
