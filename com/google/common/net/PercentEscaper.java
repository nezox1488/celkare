package com.google.common.net;

// Декомпилировано с демаппингом из: com/google/common/net/PercentEscaper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class PercentEscaper extends com.google.common.escape.UnicodeEscaper {

    // ========== ПОЛЯ ==========
    private static final char[] PLUS_SIGN;
    private static final char[] UPPER_HEX_DIGITS;
    private final boolean plusForSpace;
    private final boolean[] safeOctets;

    // ========== МЕТОДЫ ==========

    public PercentEscaper(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 44
        // Строковые константы: ".*[0-9A-Za-z].*", "Alphanumeric characters are al...", "abcdefghijklmnopqrstuvwxyzABCD..." и еще 2
        // Вызовы методов: com.google.common.escape.UnicodeEscaper.<init>, com.google.common.base.Preconditions.checkNotNull, java.lang.String.matches, java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.<init>
        // Доступ к полям: com.google.common.net.PercentEscaper.plusForSpace, com.google.common.net.PercentEscaper.safeOctets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean[] createSafeOctets(java.lang.String arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.String.toCharArray, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int nextEscapeIndex(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.CharSequence.charAt
        // Доступ к полям: com.google.common.net.PercentEscaper.safeOctets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String escape(java.lang.String arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.length, java.lang.String.charAt, com.google.common.net.PercentEscaper.escapeSlow
        // Доступ к полям: com.google.common.net.PercentEscaper.safeOctets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected char[] escape(int arg0) {
        // Байткод инструкций: 324
        // Строковые константы: "Invalid unicode character valu..."
        // Числовые константы: 65535, 1114111
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.google.common.net.PercentEscaper.safeOctets, com.google.common.net.PercentEscaper.plusForSpace, com.google.common.net.PercentEscaper.PLUS_SIGN, com.google.common.net.PercentEscaper.UPPER_HEX_DIGITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
