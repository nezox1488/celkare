package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/SimpleFormatterImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class SimpleFormatterImpl {

    // ========== ПОЛЯ ==========
    private static final int ARG_NUM_LIMIT = 256;
    private static final char LEN1_CHAR = 257;
    private static final char LEN2_CHAR = 258;
    private static final char LEN3_CHAR = 259;
    private static final char SEGMENT_LENGTH_ARGUMENT_CHAR = 65535;
    private static final int MAX_SEGMENT_LENGTH = 65279;
    private static final java.lang.String[][] COMMON_PATTERNS;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private SimpleFormatterImpl() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String compileToStringMinMaxArguments(java.lang.CharSequence arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 348
        // Строковые константы: "Argument syntax error in patte...", "" at index ", ": " и еще 6
        // Числовые константы: 65535, 65279
        // Вызовы методов: java.lang.String.contentEquals, java.lang.String.charAt, java.lang.AssertionError.<init>, java.lang.CharSequence.length, java.lang.StringBuilder.ensureCapacity и другие...
        // Доступ к полям: com.ibm.icu.impl.SimpleFormatterImpl.COMMON_PATTERNS, com.ibm.icu.impl.SimpleFormatterImpl.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getArgumentLimit(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String formatCompiledPattern(java.lang.String arg0, java.lang.CharSequence[] arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.SimpleFormatterImpl.formatAndAppend, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatRawPattern(java.lang.String arg0, int arg1, int arg2, java.lang.CharSequence[] arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.SimpleFormatterImpl.compileToStringMinMaxArguments, java.lang.StringBuilder.setLength, com.ibm.icu.impl.SimpleFormatterImpl.formatAndAppend, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuilder formatAndAppend(java.lang.String arg0, java.lang.StringBuilder arg1, int[] arg2, java.lang.CharSequence[] arg3) {
        // Байткод инструкций: 27
        // Строковые константы: "Too few values."
        // Вызовы методов: com.ibm.icu.impl.SimpleFormatterImpl.getArgumentLimit, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.SimpleFormatterImpl.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuilder formatAndReplace(java.lang.String arg0, java.lang.StringBuilder arg1, int[] arg2, java.lang.CharSequence[] arg3) {
        // Байткод инструкций: 83
        // Строковые константы: "Too few values."
        // Вызовы методов: com.ibm.icu.impl.SimpleFormatterImpl.getArgumentLimit, java.lang.IllegalArgumentException.<init>, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getTextWithNoArguments(java.lang.String arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.SimpleFormatterImpl.getArgumentLimit, java.lang.StringBuilder.<init>, java.lang.String.charAt, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.StringBuilder format(java.lang.String arg0, java.lang.CharSequence[] arg1, java.lang.StringBuilder arg2, java.lang.String arg3, boolean arg4, int[] arg5) {
        // Байткод инструкций: 114
        // Строковые константы: "Value must not be same object ..."
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.length, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
