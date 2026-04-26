package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/Punycode.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Punycode {

    // ========== ПОЛЯ ==========
    private static final int BASE = 36;
    private static final int TMIN = 1;
    private static final int TMAX = 26;
    private static final int SKEW = 38;
    private static final int DAMP = 700;
    private static final int INITIAL_BIAS = 72;
    private static final int INITIAL_N = 128;
    private static final char HYPHEN = 45;
    private static final char DELIMITER = 45;
    private static final int ZERO = 48;
    private static final int SMALL_A = 97;
    private static final int SMALL_Z = 122;
    private static final int CAPITAL_A = 65;
    private static final int CAPITAL_Z = 90;
    static final int[] basicToDigit;

    // ========== МЕТОДЫ ==========

    public Punycode() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int adaptBias(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 42
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static char asciiCaseMap(char arg0, boolean arg1) {
        // Байткод инструкций: 29
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private static char digitToBasic(int arg0, boolean arg1) {
        // Байткод инструкций: 22
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static java.lang.StringBuilder encode(java.lang.CharSequence arg0, boolean[] arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 305
        // Строковые константы: "Illegal char found", "Internal program error"
        // Числовые константы: 2147483647, 2147483647, 2147483647, 2147483647
        // Вызовы методов: java.lang.CharSequence.length, java.lang.StringBuilder.<init>, java.lang.CharSequence.charAt, com.ibm.icu.impl.Punycode.isBasic, com.ibm.icu.impl.Punycode.asciiCaseMap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isBasic(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isBasicUpperCase(int arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isSurrogate(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 55296
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.StringBuilder decode(java.lang.CharSequence arg0, boolean[] arg1) throws com.ibm.icu.text.StringPrepParseException {
        // Байткод инструкций: 342
        // Строковые константы: "Illegal char found", "Illegal char found", "Invalid char found" и еще 4
        // Числовые константы: 1000000000, 2147483647, 2147483647, 2147483647, 1114111
        // Вызовы методов: java.lang.CharSequence.length, java.lang.StringBuilder.<init>, java.lang.CharSequence.charAt, com.ibm.icu.impl.Punycode.isBasic, com.ibm.icu.text.StringPrepParseException.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.Punycode.basicToDigit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
