package com.google.common.escape;

// Декомпилировано с демаппингом из: com/google/common/escape/CharEscaper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class CharEscaper extends com.google.common.escape.Escaper {

    // ========== ПОЛЯ ==========
    private static final int DEST_PAD_MULTIPLIER = 2;

    // ========== МЕТОДЫ ==========

    protected CharEscaper() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.escape.Escaper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String escape(java.lang.String arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.length, java.lang.String.charAt, com.google.common.escape.CharEscaper.escape, com.google.common.escape.CharEscaper.escapeSlow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.String escapeSlow(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 125
        // Вызовы методов: java.lang.String.length, com.google.common.escape.Platform.charBufferFromThreadLocal, java.lang.String.charAt, com.google.common.escape.CharEscaper.escape, com.google.common.escape.CharEscaper.growBuffer и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract char[] escape(char arg0);

    private static char[] growBuffer(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 22
        // Строковые константы: "Cannot increase internal buffe..."
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
