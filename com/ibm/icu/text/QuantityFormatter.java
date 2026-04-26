package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/QuantityFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class QuantityFormatter {

    // ========== ПОЛЯ ==========
    private final com.ibm.icu.text.SimpleFormatter[] templates;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public QuantityFormatter() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.COUNT, com.ibm.icu.text.QuantityFormatter.templates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addIfAbsent(java.lang.CharSequence arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.indexFromString, com.ibm.icu.text.SimpleFormatter.compileMinMaxArguments
        // Доступ к полям: com.ibm.icu.text.QuantityFormatter.templates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isValid() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.text.QuantityFormatter.templates, com.ibm.icu.impl.StandardPlural.OTHER_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String format(double arg0, com.ibm.icu.text.NumberFormat arg1, com.ibm.icu.text.PluralRules arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.text.NumberFormat.format, com.ibm.icu.text.QuantityFormatter.selectPlural, com.ibm.icu.impl.StandardPlural.ordinal, java.lang.AssertionError.<init>, com.ibm.icu.text.SimpleFormatter.format
        // Доступ к полям: com.ibm.icu.text.QuantityFormatter.templates, com.ibm.icu.impl.StandardPlural.OTHER_INDEX, com.ibm.icu.text.QuantityFormatter.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.SimpleFormatter getByVariant(java.lang.CharSequence arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.text.QuantityFormatter.isValid, java.lang.AssertionError.<init>, com.ibm.icu.impl.StandardPlural.indexOrOtherIndexFromString
        // Доступ к полям: com.ibm.icu.text.QuantityFormatter.$assertionsDisabled, com.ibm.icu.text.QuantityFormatter.templates, com.ibm.icu.impl.StandardPlural.OTHER_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.StandardPlural selectPlural(double arg0, com.ibm.icu.text.NumberFormat arg1, com.ibm.icu.text.PluralRules arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.text.DecimalFormat.getFixedDecimal, com.ibm.icu.text.PluralRules.select, com.ibm.icu.impl.StandardPlural.orOtherFromString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuilder format(java.lang.String arg0, java.lang.CharSequence arg1, java.lang.StringBuilder arg2, java.text.FieldPosition arg3) {
        // Байткод инструкций: 52
        // Вызовы методов: com.ibm.icu.impl.SimpleFormatterImpl.formatAndAppend, java.text.FieldPosition.getBeginIndex, java.text.FieldPosition.getEndIndex, java.text.FieldPosition.setBeginIndex, java.text.FieldPosition.setEndIndex и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
