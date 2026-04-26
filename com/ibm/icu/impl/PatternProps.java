package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/PatternProps.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class PatternProps {

    // ========== ПОЛЯ ==========
    private static final byte[] latin1;
    private static final byte[] index2000;
    private static final int[] syntax2000;
    private static final int[] syntaxOrWhiteSpace2000;

    // ========== МЕТОДЫ ==========

    public PatternProps() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isSyntax(int arg0) {
        // Байткод инструкций: 76
        // Числовые константы: 64830, 65094, 64831, 65093
        // Доступ к полям: com.ibm.icu.impl.PatternProps.latin1, com.ibm.icu.impl.PatternProps.syntax2000, com.ibm.icu.impl.PatternProps.index2000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isSyntaxOrWhiteSpace(int arg0) {
        // Байткод инструкций: 75
        // Числовые константы: 64830, 65094, 64831, 65093
        // Доступ к полям: com.ibm.icu.impl.PatternProps.latin1, com.ibm.icu.impl.PatternProps.syntaxOrWhiteSpace2000, com.ibm.icu.impl.PatternProps.index2000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isWhiteSpace(int arg0) {
        // Байткод инструкций: 42
        // Доступ к полям: com.ibm.icu.impl.PatternProps.latin1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int skipWhiteSpace(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.ibm.icu.impl.PatternProps.isWhiteSpace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String trimWhiteSpace(java.lang.String arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.PatternProps.isWhiteSpace, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isIdentifier(java.lang.CharSequence arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.ibm.icu.impl.PatternProps.isSyntaxOrWhiteSpace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isIdentifier(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.impl.PatternProps.isSyntaxOrWhiteSpace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int skipIdentifier(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.ibm.icu.impl.PatternProps.isSyntaxOrWhiteSpace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
