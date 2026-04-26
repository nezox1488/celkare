package com.google.common.escape;

// Декомпилировано с демаппингом из: com/google/common/escape/ArrayBasedUnicodeEscaper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ArrayBasedUnicodeEscaper extends com.google.common.escape.UnicodeEscaper {

    // ========== ПОЛЯ ==========
    private final char[][] replacements;
    private final int replacementsLength;
    private final int safeMin;
    private final int safeMax;
    private final char safeMinChar;
    private final char safeMaxChar;

    // ========== МЕТОДЫ ==========

    protected ArrayBasedUnicodeEscaper(java.util.Map arg0, int arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.escape.ArrayBasedEscaperMap.create, com.google.common.escape.ArrayBasedUnicodeEscaper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ArrayBasedUnicodeEscaper(com.google.common.escape.ArrayBasedEscaperMap arg0, int arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 51
        // Числовые константы: 2147483647, 55296, 65535, 55295
        // Вызовы методов: com.google.common.escape.UnicodeEscaper.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.escape.ArrayBasedEscaperMap.getReplacementArray, java.lang.Math.min и другие...
        // Доступ к полям: com.google.common.escape.ArrayBasedUnicodeEscaper.replacements, com.google.common.escape.ArrayBasedUnicodeEscaper.replacementsLength, com.google.common.escape.ArrayBasedUnicodeEscaper.safeMin, com.google.common.escape.ArrayBasedUnicodeEscaper.safeMax, com.google.common.escape.ArrayBasedUnicodeEscaper.safeMinChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String escape(java.lang.String arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.length, java.lang.String.charAt, com.google.common.escape.ArrayBasedUnicodeEscaper.escapeSlow
        // Доступ к полям: com.google.common.escape.ArrayBasedUnicodeEscaper.replacementsLength, com.google.common.escape.ArrayBasedUnicodeEscaper.replacements, com.google.common.escape.ArrayBasedUnicodeEscaper.safeMaxChar, com.google.common.escape.ArrayBasedUnicodeEscaper.safeMinChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final int nextEscapeIndex(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.CharSequence.charAt
        // Доступ к полям: com.google.common.escape.ArrayBasedUnicodeEscaper.replacementsLength, com.google.common.escape.ArrayBasedUnicodeEscaper.replacements, com.google.common.escape.ArrayBasedUnicodeEscaper.safeMaxChar, com.google.common.escape.ArrayBasedUnicodeEscaper.safeMinChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final char[] escape(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.escape.ArrayBasedUnicodeEscaper.escapeUnsafe
        // Доступ к полям: com.google.common.escape.ArrayBasedUnicodeEscaper.replacementsLength, com.google.common.escape.ArrayBasedUnicodeEscaper.replacements, com.google.common.escape.ArrayBasedUnicodeEscaper.safeMin, com.google.common.escape.ArrayBasedUnicodeEscaper.safeMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract char[] escapeUnsafe(int arg0);

}
