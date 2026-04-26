package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/NameAbbreviator$MaxElementAbbreviator$Strategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract enum NameAbbreviator$MaxElementAbbreviator$Strategy extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.core.pattern.NameAbbreviator$MaxElementAbbreviator$Strategy DROP;
    public static final org.apache.logging.log4j.core.pattern.NameAbbreviator$MaxElementAbbreviator$Strategy RETAIN;
    final int minCount;
    private static final org.apache.logging.log4j.core.pattern.NameAbbreviator$MaxElementAbbreviator$Strategy[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.pattern.NameAbbreviator$MaxElementAbbreviator$Strategy[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.apache.logging.log4j.core.pattern.NameAbbreviator$MaxElementAbbreviator$Strategy;.clone
        // Доступ к полям: org.apache.logging.log4j.core.pattern.NameAbbreviator$MaxElementAbbreviator$Strategy.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.pattern.NameAbbreviator$MaxElementAbbreviator$Strategy valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private NameAbbreviator$MaxElementAbbreviator$Strategy(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.NameAbbreviator$MaxElementAbbreviator$Strategy.minCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void abbreviate(int arg0, java.lang.String arg1, java.lang.StringBuilder arg2);

    NameAbbreviator$MaxElementAbbreviator$Strategy(java.lang.String arg0, int arg1, int arg2, org.apache.logging.log4j.core.pattern.NameAbbreviator$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.pattern.NameAbbreviator$MaxElementAbbreviator$Strategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
