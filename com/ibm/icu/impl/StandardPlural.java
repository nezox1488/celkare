package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/StandardPlural.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final enum StandardPlural extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final com.ibm.icu.impl.StandardPlural ZERO;
    public static final com.ibm.icu.impl.StandardPlural ONE;
    public static final com.ibm.icu.impl.StandardPlural TWO;
    public static final com.ibm.icu.impl.StandardPlural FEW;
    public static final com.ibm.icu.impl.StandardPlural MANY;
    public static final com.ibm.icu.impl.StandardPlural OTHER;
    public static final int OTHER_INDEX;
    public static final java.util.List VALUES;
    public static final int COUNT;
    private final java.lang.String keyword;
    private static final com.ibm.icu.impl.StandardPlural[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.StandardPlural[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.ibm.icu.impl.StandardPlural;.clone
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.StandardPlural valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private StandardPlural(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.keyword
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getKeyword() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.keyword
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.impl.StandardPlural orNullFromString(java.lang.CharSequence arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "one", "two", "few" и еще 3
        // Вызовы методов: java.lang.CharSequence.length, java.lang.String.contentEquals
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.ONE, com.ibm.icu.impl.StandardPlural.TWO, com.ibm.icu.impl.StandardPlural.FEW, com.ibm.icu.impl.StandardPlural.MANY, com.ibm.icu.impl.StandardPlural.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.impl.StandardPlural orOtherFromString(java.lang.CharSequence arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.orNullFromString
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.OTHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.impl.StandardPlural fromString(java.lang.CharSequence arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.orNullFromString, java.lang.CharSequence.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final int indexOrNegativeFromString(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.orNullFromString, com.ibm.icu.impl.StandardPlural.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int indexOrOtherIndexFromString(java.lang.CharSequence arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.orNullFromString, com.ibm.icu.impl.StandardPlural.ordinal
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.OTHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int indexFromString(java.lang.CharSequence arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.orNullFromString, com.ibm.icu.impl.StandardPlural.ordinal, java.lang.CharSequence.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
