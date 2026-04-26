package com.google.common.escape;

// Декомпилировано с демаппингом из: com/google/common/escape/ArrayBasedCharEscaper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ArrayBasedCharEscaper extends com.google.common.escape.CharEscaper {

    // ========== ПОЛЯ ==========
    private final char[][] replacements;
    private final int replacementsLength;
    private final char safeMin;
    private final char safeMax;

    // ========== МЕТОДЫ ==========

    protected ArrayBasedCharEscaper(java.util.Map arg0, char arg1, char arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.escape.ArrayBasedEscaperMap.create, com.google.common.escape.ArrayBasedCharEscaper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ArrayBasedCharEscaper(com.google.common.escape.ArrayBasedEscaperMap arg0, char arg1, char arg2) {
        // Байткод инструкций: 29
        // Числовые константы: 65535
        // Вызовы методов: com.google.common.escape.CharEscaper.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.escape.ArrayBasedEscaperMap.getReplacementArray
        // Доступ к полям: com.google.common.escape.ArrayBasedCharEscaper.replacements, com.google.common.escape.ArrayBasedCharEscaper.replacementsLength, com.google.common.escape.ArrayBasedCharEscaper.safeMin, com.google.common.escape.ArrayBasedCharEscaper.safeMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String escape(java.lang.String arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.length, java.lang.String.charAt, com.google.common.escape.ArrayBasedCharEscaper.escapeSlow
        // Доступ к полям: com.google.common.escape.ArrayBasedCharEscaper.replacementsLength, com.google.common.escape.ArrayBasedCharEscaper.replacements, com.google.common.escape.ArrayBasedCharEscaper.safeMax, com.google.common.escape.ArrayBasedCharEscaper.safeMin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final char[] escape(char arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.escape.ArrayBasedCharEscaper.escapeUnsafe
        // Доступ к полям: com.google.common.escape.ArrayBasedCharEscaper.replacementsLength, com.google.common.escape.ArrayBasedCharEscaper.replacements, com.google.common.escape.ArrayBasedCharEscaper.safeMin, com.google.common.escape.ArrayBasedCharEscaper.safeMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract char[] escapeUnsafe(char arg0);

}
