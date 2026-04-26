package com.google.common.escape;

// Декомпилировано с демаппингом из: com/google/common/escape/Escapers.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Escapers {

    // ========== ПОЛЯ ==========
    private static final com.google.common.escape.Escaper NULL_ESCAPER;

    // ========== МЕТОДЫ ==========

    private Escapers() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.escape.Escaper nullEscaper() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.escape.Escapers.NULL_ESCAPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.escape.Escapers$Builder builder() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.escape.Escapers$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.escape.UnicodeEscaper asUnicodeEscaper(com.google.common.escape.Escaper arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Cannot create a UnicodeEscaper..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.escape.Escapers.wrap, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String computeReplacement(com.google.common.escape.CharEscaper arg0, char arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.escape.CharEscaper.escape, com.google.common.escape.Escapers.stringOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String computeReplacement(com.google.common.escape.UnicodeEscaper arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.escape.UnicodeEscaper.escape, com.google.common.escape.Escapers.stringOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String stringOrNull(char[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.escape.UnicodeEscaper wrap(com.google.common.escape.CharEscaper arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.escape.Escapers$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
