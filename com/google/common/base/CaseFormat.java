package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CaseFormat.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract enum CaseFormat extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final com.google.common.base.CaseFormat LOWER_HYPHEN;
    public static final com.google.common.base.CaseFormat LOWER_UNDERSCORE;
    public static final com.google.common.base.CaseFormat LOWER_CAMEL;
    public static final com.google.common.base.CaseFormat UPPER_CAMEL;
    public static final com.google.common.base.CaseFormat UPPER_UNDERSCORE;
    private final com.google.common.base.CharMatcher wordBoundary;
    private final java.lang.String wordSeparator;
    private static final com.google.common.base.CaseFormat[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.google.common.base.CaseFormat[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.google.common.base.CaseFormat;.clone
        // Доступ к полям: com.google.common.base.CaseFormat.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.CaseFormat valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private CaseFormat(java.lang.String arg0, int arg1, com.google.common.base.CharMatcher arg2, java.lang.String arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: com.google.common.base.CaseFormat.wordBoundary, com.google.common.base.CaseFormat.wordSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String method5(com.google.common.base.CaseFormat arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.CaseFormat.convert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String convert(com.google.common.base.CaseFormat arg0, java.lang.String arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: com.google.common.base.CharMatcher.indexIn, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.substring, com.google.common.base.CaseFormat.normalizeFirstWord и другие...
        // Доступ к полям: com.google.common.base.CaseFormat.wordBoundary, com.google.common.base.CaseFormat.wordSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Converter converterTo(com.google.common.base.CaseFormat arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.CaseFormat$StringConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.lang.String normalizeWord(java.lang.String arg0);

    private java.lang.String normalizeFirstWord(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Ascii.toLowerCase, com.google.common.base.CaseFormat.normalizeWord
        // Доступ к полям: com.google.common.base.CaseFormat.LOWER_CAMEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String firstCharOnlyToUpper(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.String.isEmpty, java.lang.StringBuilder.<init>, java.lang.String.charAt, com.google.common.base.Ascii.toUpperCase, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    CaseFormat(java.lang.String arg0, int arg1, com.google.common.base.CharMatcher arg2, java.lang.String arg3, com.google.common.base.CaseFormat$1 arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.CaseFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String access$100(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.CaseFormat.firstCharOnlyToUpper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
