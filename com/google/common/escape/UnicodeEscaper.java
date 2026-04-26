package com.google.common.escape;

// Декомпилировано с демаппингом из: com/google/common/escape/UnicodeEscaper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class UnicodeEscaper extends com.google.common.escape.Escaper {

    // ========== ПОЛЯ ==========
    private static final int DEST_PAD = 32;

    // ========== МЕТОДЫ ==========

    protected UnicodeEscaper() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.escape.Escaper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract char[] escape(int arg0);

    protected int nextEscapeIndex(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.escape.UnicodeEscaper.codePointAt, com.google.common.escape.UnicodeEscaper.escape, java.lang.Character.isSupplementaryCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String escape(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.length, com.google.common.escape.UnicodeEscaper.nextEscapeIndex, com.google.common.escape.UnicodeEscaper.escapeSlow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.String escapeSlow(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 148
        // Строковые константы: "Trailing high surrogate at end..."
        // Вызовы методов: java.lang.String.length, com.google.common.escape.Platform.charBufferFromThreadLocal, com.google.common.escape.UnicodeEscaper.codePointAt, java.lang.IllegalArgumentException.<init>, com.google.common.escape.UnicodeEscaper.escape и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static int codePointAt(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 104
        // Строковые константы: "Expected low surrogate but got...", "' with value ", " at index " и еще 8
        // Числовые константы: 55296, 57343, 56319
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.CharSequence.charAt, java.lang.Character.isLowSurrogate, java.lang.Character.toCodePoint, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static char[] growBuffer(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 22
        // Строковые константы: "Cannot increase internal buffe..."
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
