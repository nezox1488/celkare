package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/FormattedValueStringBuilderImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class FormattedValueStringBuilderImpl {

    // ========== ПОЛЯ ==========
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public FormattedValueStringBuilderImpl() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean nextFieldPosition(com.ibm.icu.impl.FormattedStringBuilder arg0, java.text.FieldPosition arg1) {
        // Байткод инструкций: 130
        // Строковые константы: "You must pass an instance of c..."
        // Вызовы методов: java.text.FieldPosition.getFieldAttribute, java.text.FieldPosition.getField, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass и другие...
        // Доступ к полям: com.ibm.icu.text.NumberFormat$Field.INTEGER, com.ibm.icu.text.NumberFormat$Field.FRACTION, com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.length, com.ibm.icu.impl.FormattedStringBuilder.fields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.text.AttributedCharacterIterator toCharacterIterator(com.ibm.icu.impl.FormattedStringBuilder arg0, java.text.Format$Field arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.text.ConstrainedFieldPosition.<init>, com.ibm.icu.impl.FormattedStringBuilder.toString, java.text.AttributedString.<init>, com.ibm.icu.impl.FormattedValueStringBuilderImpl.nextPosition, com.ibm.icu.text.ConstrainedFieldPosition.getField
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean nextPosition(com.ibm.icu.impl.FormattedStringBuilder arg0, com.ibm.icu.text.ConstrainedFieldPosition arg1, java.text.Format$Field arg2) {
        // Байткод инструкций: 252
        // Вызовы методов: com.ibm.icu.text.ConstrainedFieldPosition.getLimit, com.ibm.icu.impl.FormattedValueStringBuilderImpl.trimBack, com.ibm.icu.impl.FormattedValueStringBuilderImpl.trimFront, com.ibm.icu.text.ConstrainedFieldPosition.setState, com.ibm.icu.text.ConstrainedFieldPosition.matchesField и другие...
        // Доступ к полям: com.ibm.icu.impl.FormattedStringBuilder.zero, com.ibm.icu.impl.FormattedStringBuilder.length, com.ibm.icu.impl.FormattedStringBuilder.fields, com.ibm.icu.impl.FormattedValueStringBuilderImpl$NullField.END, com.ibm.icu.text.NumberFormat$Field.GROUPING_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isIntOrGroup(java.text.Format$Field arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.text.NumberFormat$Field.INTEGER, com.ibm.icu.text.NumberFormat$Field.GROUPING_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isNumericField(java.text.Format$Field arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int trimBack(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.StaticUnicodeSets.get, com.ibm.icu.text.UnicodeSet.spanBack
        // Доступ к полям: com.ibm.icu.impl.StaticUnicodeSets$Key.DEFAULT_IGNORABLES, com.ibm.icu.text.UnicodeSet$SpanCondition.CONTAINED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int trimFront(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.StaticUnicodeSets.get, com.ibm.icu.text.UnicodeSet.span
        // Доступ к полям: com.ibm.icu.impl.StaticUnicodeSets$Key.DEFAULT_IGNORABLES, com.ibm.icu.text.UnicodeSet$SpanCondition.CONTAINED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
