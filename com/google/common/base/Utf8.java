package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Utf8.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Utf8 {

    // ========== МЕТОДЫ ==========

    public static int encodedLength(java.lang.CharSequence arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "UTF-8 length does not fit in i..."
        // Числовые константы: 4294967296
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.google.common.base.Utf8.encodedLengthGeneral, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int encodedLengthGeneral(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 54
        // Числовые константы: 55296, 57343
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, java.lang.Character.codePointAt, com.google.common.base.Utf8.unpairedSurrogateMsg, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isWellFormed(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Utf8.isWellFormed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isWellFormed(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndexes, com.google.common.base.Utf8.isWellFormedSlowPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isWellFormedSlowPath(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 126
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String unpairedSurrogateMsg(int arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Unpaired surrogate at index "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Utf8() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
