package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Strings.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Strings {

    // ========== МЕТОДЫ ==========

    private Strings() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String nullToEmpty(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Строковые константы: ""
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String emptyToNull(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Strings.isNullOrEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isNullOrEmpty(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.Platform.stringIsNullOrEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String padStart(java.lang.String arg0, int arg1, char arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String padEnd(java.lang.String arg0, int arg1, char arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String repeat(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 97
        // Строковые константы: "invalid count: %s", "", "Required array size too large:..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String commonPrefix(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.CharSequence.length, java.lang.Math.min, java.lang.CharSequence.charAt, com.google.common.base.Strings.validSurrogatePairAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String commonSuffix(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 69
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.CharSequence.length, java.lang.Math.min, java.lang.CharSequence.charAt, com.google.common.base.Strings.validSurrogatePairAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean validSurrogatePairAt(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, java.lang.Character.isHighSurrogate, java.lang.Character.isLowSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
