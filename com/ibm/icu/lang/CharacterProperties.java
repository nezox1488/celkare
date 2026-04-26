package com.ibm.icu.lang;

// Декомпилировано с демаппингом из: com/ibm/icu/lang/CharacterProperties.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CharacterProperties {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.text.UnicodeSet[] sets;
    private static final com.ibm.icu.util.CodePointMap[] maps;

    // ========== МЕТОДЫ ==========

    private CharacterProperties() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.ibm.icu.text.UnicodeSet makeSet(int arg0) {
        // Байткод инструкций: 69
        // Числовые константы: 1114111
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.impl.CharacterPropertiesImpl.getInclusionsForProperty, com.ibm.icu.text.UnicodeSet.getRangeCount, com.ibm.icu.text.UnicodeSet.getRangeEnd, com.ibm.icu.text.UnicodeSet.getRangeStart и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.CodePointMap makeMap(int arg0) {
        // Байткод инструкций: 119
        // Числовые константы: 1114111, 65535
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie.<init>, com.ibm.icu.impl.CharacterPropertiesImpl.getInclusionsForProperty, com.ibm.icu.text.UnicodeSet.getRangeCount, com.ibm.icu.text.UnicodeSet.getRangeEnd, com.ibm.icu.text.UnicodeSet.getRangeStart и другие...
        // Доступ к полям: com.ibm.icu.util.CodePointTrie$Type.FAST, com.ibm.icu.util.CodePointTrie$Type.SMALL, com.ibm.icu.util.CodePointTrie$ValueWidth.BITS_8, com.ibm.icu.util.CodePointTrie$ValueWidth.BITS_16, com.ibm.icu.util.CodePointTrie$ValueWidth.BITS_32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.UnicodeSet getBinaryPropertySet(int arg0) {
        // Байткод инструкций: 52
        // Строковые константы: "", " is not a constant for a UProp..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.ibm.icu.lang.CharacterProperties.makeSet и другие...
        // Доступ к полям: com.ibm.icu.lang.CharacterProperties.sets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.util.CodePointMap getIntPropertyMap(int arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "", " is not a constant for a UProp..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.ibm.icu.lang.CharacterProperties.makeMap и другие...
        // Доступ к полям: com.ibm.icu.lang.CharacterProperties.maps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
