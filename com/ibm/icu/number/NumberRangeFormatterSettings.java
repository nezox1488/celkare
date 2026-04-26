package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/NumberRangeFormatterSettings.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class NumberRangeFormatterSettings {

    // ========== ПОЛЯ ==========
    static final int KEY_MACROS = 0;
    static final int KEY_LOCALE = 1;
    static final int KEY_FORMATTER_1 = 2;
    static final int KEY_FORMATTER_2 = 3;
    static final int KEY_SAME_FORMATTERS = 4;
    static final int KEY_COLLAPSE = 5;
    static final int KEY_IDENTITY_FALLBACK = 6;
    static final int KEY_MAX = 7;
    private final com.ibm.icu.number.NumberRangeFormatterSettings parent;
    private final int key;
    private final java.lang.Object value;
    private volatile com.ibm.icu.impl.number.range.RangeMacroProps resolvedMacros;

    // ========== МЕТОДЫ ==========

    NumberRangeFormatterSettings(com.ibm.icu.number.NumberRangeFormatterSettings arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.number.NumberRangeFormatterSettings.parent, com.ibm.icu.number.NumberRangeFormatterSettings.key, com.ibm.icu.number.NumberRangeFormatterSettings.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.number.NumberRangeFormatterSettings numberFormatterBoth(com.ibm.icu.number.UnlocalizedNumberFormatter arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Boolean.valueOf, com.ibm.icu.number.NumberRangeFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberRangeFormatterSettings numberFormatterFirst(com.ibm.icu.number.UnlocalizedNumberFormatter arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Boolean.valueOf, com.ibm.icu.number.NumberRangeFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberRangeFormatterSettings numberFormatterSecond(com.ibm.icu.number.UnlocalizedNumberFormatter arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Boolean.valueOf, com.ibm.icu.number.NumberRangeFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberRangeFormatterSettings collapse(com.ibm.icu.number.NumberRangeFormatter$RangeCollapse arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberRangeFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberRangeFormatterSettings identityFallback(com.ibm.icu.number.NumberRangeFormatter$RangeIdentityFallback arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberRangeFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.ibm.icu.number.NumberRangeFormatterSettings create(int arg0, java.lang.Object arg1);

    com.ibm.icu.impl.number.range.RangeMacroProps resolve() {
        // Байткод инструкций: 134
        // Строковые константы: "Unknown key: "
        // Вызовы методов: com.ibm.icu.impl.number.range.RangeMacroProps.<init>, java.lang.Boolean.booleanValue, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.number.NumberRangeFormatterSettings.resolvedMacros, com.ibm.icu.number.NumberRangeFormatterSettings.key, com.ibm.icu.impl.number.range.RangeMacroProps.loc, com.ibm.icu.number.NumberRangeFormatterSettings.value, com.ibm.icu.impl.number.range.RangeMacroProps.formatter1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberRangeFormatterSettings.resolve, com.ibm.icu.impl.number.range.RangeMacroProps.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.number.NumberRangeFormatterSettings.resolve, com.ibm.icu.impl.number.range.RangeMacroProps.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
