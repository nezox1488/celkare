package com.ibm.icu.impl.number.range;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/range/StandardPluralRanges.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StandardPluralRanges {

    // ========== ПОЛЯ ==========
    com.ibm.icu.impl.StandardPlural[] flatTriples;
    int numTriples;

    // ========== МЕТОДЫ ==========

    private static void getPluralRangesData(com.ibm.icu.util.ULocale arg0, com.ibm.icu.impl.number.range.StandardPluralRanges arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "pluralRanges", "locales/" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.util.UResourceBundle.getBundleInstance, java.lang.StringBuilder.append, com.ibm.icu.util.ULocale.getLanguage, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StandardPluralRanges(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.number.range.StandardPluralRanges.getPluralRangesData
        // Доступ к полям: com.ibm.icu.impl.number.range.StandardPluralRanges.numTriples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addPluralRange(com.ibm.icu.impl.StandardPlural arg0, com.ibm.icu.impl.StandardPlural arg1, com.ibm.icu.impl.StandardPlural arg2) {
        // Байткод инструкций: 35
        // Доступ к полям: com.ibm.icu.impl.number.range.StandardPluralRanges.flatTriples, com.ibm.icu.impl.number.range.StandardPluralRanges.numTriples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setCapacity(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.impl.number.range.StandardPluralRanges.flatTriples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.StandardPlural resolve(com.ibm.icu.impl.StandardPlural arg0, com.ibm.icu.impl.StandardPlural arg1) {
        // Байткод инструкций: 40
        // Доступ к полям: com.ibm.icu.impl.number.range.StandardPluralRanges.numTriples, com.ibm.icu.impl.number.range.StandardPluralRanges.flatTriples, com.ibm.icu.impl.StandardPlural.OTHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(com.ibm.icu.impl.number.range.StandardPluralRanges arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.range.StandardPluralRanges.setCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(com.ibm.icu.impl.number.range.StandardPluralRanges arg0, com.ibm.icu.impl.StandardPlural arg1, com.ibm.icu.impl.StandardPlural arg2, com.ibm.icu.impl.StandardPlural arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.number.range.StandardPluralRanges.addPluralRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
