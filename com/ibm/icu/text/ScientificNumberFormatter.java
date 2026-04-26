package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/ScientificNumberFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ScientificNumberFormatter {

    // ========== ПОЛЯ ==========
    private final java.lang.String preExponent;
    private final com.ibm.icu.text.DecimalFormat fmt;
    private final com.ibm.icu.text.ScientificNumberFormatter$Style style;
    private static final com.ibm.icu.text.ScientificNumberFormatter$Style SUPER_SCRIPT;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.ScientificNumberFormatter getSuperscriptInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.ScientificNumberFormatter.getInstanceForLocale
        // Доступ к полям: com.ibm.icu.text.ScientificNumberFormatter.SUPER_SCRIPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.ScientificNumberFormatter getSuperscriptInstance(com.ibm.icu.text.DecimalFormat arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.ScientificNumberFormatter.getInstance
        // Доступ к полям: com.ibm.icu.text.ScientificNumberFormatter.SUPER_SCRIPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.ScientificNumberFormatter getMarkupInstance(com.ibm.icu.util.ULocale arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.ScientificNumberFormatter$MarkupStyle.<init>, com.ibm.icu.text.ScientificNumberFormatter.getInstanceForLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.ScientificNumberFormatter getMarkupInstance(com.ibm.icu.text.DecimalFormat arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.ScientificNumberFormatter$MarkupStyle.<init>, com.ibm.icu.text.ScientificNumberFormatter.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.text.DecimalFormat.formatToCharacterIterator, com.ibm.icu.text.ScientificNumberFormatter$Style.format
        // Доступ к полям: com.ibm.icu.text.ScientificNumberFormatter.fmt, com.ibm.icu.text.ScientificNumberFormatter.style, com.ibm.icu.text.ScientificNumberFormatter.preExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getPreExponent(com.ibm.icu.text.DecimalFormatSymbols arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.DecimalFormatSymbols.getExponentMultiplicationSign, java.lang.StringBuilder.append, com.ibm.icu.text.DecimalFormatSymbols.getDigits, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.ScientificNumberFormatter getInstance(com.ibm.icu.text.DecimalFormat arg0, com.ibm.icu.text.ScientificNumberFormatter$Style arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.DecimalFormat.getDecimalFormatSymbols, com.ibm.icu.text.DecimalFormat.clone, com.ibm.icu.text.ScientificNumberFormatter.getPreExponent, com.ibm.icu.text.ScientificNumberFormatter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.ScientificNumberFormatter getInstanceForLocale(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.ScientificNumberFormatter$Style arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.DecimalFormat.getScientificInstance, com.ibm.icu.text.DecimalFormat.getDecimalFormatSymbols, com.ibm.icu.text.ScientificNumberFormatter.getPreExponent, com.ibm.icu.text.ScientificNumberFormatter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ScientificNumberFormatter(com.ibm.icu.text.DecimalFormat arg0, java.lang.String arg1, com.ibm.icu.text.ScientificNumberFormatter$Style arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.ScientificNumberFormatter.fmt, com.ibm.icu.text.ScientificNumberFormatter.preExponent, com.ibm.icu.text.ScientificNumberFormatter.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
