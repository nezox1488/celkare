package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICULocaleService$LocaleKey.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ICULocaleService$LocaleKey extends com.ibm.icu.impl.ICUService$Key {

    // ========== ПОЛЯ ==========
    private int kind;
    private int varstart;
    private java.lang.String primaryID;
    private java.lang.String fallbackID;
    private java.lang.String currentID;
    public static final int KIND_ANY = -1;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.ICULocaleService$LocaleKey createWithCanonicalFallback(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService$LocaleKey.createWithCanonicalFallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.ICULocaleService$LocaleKey createWithCanonicalFallback(java.lang.String arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.util.ULocale.getName, com.ibm.icu.impl.ICULocaleService$LocaleKey.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.ICULocaleService$LocaleKey createWithCanonical(com.ibm.icu.util.ULocale arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.util.ULocale.getName, com.ibm.icu.impl.ICULocaleService$LocaleKey.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected ICULocaleService$LocaleKey(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 90
        // Строковые константы: "root", "", "root" и еще 1
        // Вызовы методов: com.ibm.icu.impl.ICUService$Key.<init>, java.lang.String.equalsIgnoreCase, java.lang.String.indexOf, java.lang.String.regionMatches, java.lang.String.substring и другие...
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$LocaleKey.kind, com.ibm.icu.impl.ICULocaleService$LocaleKey.primaryID, com.ibm.icu.impl.ICULocaleService$LocaleKey.fallbackID, com.ibm.icu.impl.ICULocaleService$LocaleKey.varstart, com.ibm.icu.impl.ICULocaleService$LocaleKey.currentID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String prefix() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService$LocaleKey.kind, java.lang.Integer.toString
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$LocaleKey.kind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int kind() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$LocaleKey.kind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String canonicalID() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$LocaleKey.primaryID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String currentID() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$LocaleKey.currentID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String currentDescriptor() {
        // Байткод инструкций: 49
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService$LocaleKey.currentID, java.lang.StringBuilder.<init>, com.ibm.icu.impl.ICULocaleService$LocaleKey.prefix, java.lang.StringBuilder.append, java.lang.String.length
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$LocaleKey.kind, com.ibm.icu.impl.ICULocaleService$LocaleKey.varstart, com.ibm.icu.impl.ICULocaleService$LocaleKey.primaryID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale canonicalLocale() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$LocaleKey.primaryID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale currentLocale() {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.substring, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$LocaleKey.varstart, com.ibm.icu.impl.ICULocaleService$LocaleKey.currentID, com.ibm.icu.impl.ICULocaleService$LocaleKey.primaryID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean fallback() {
        // Байткод инструкций: 60
        // Строковые константы: ""
        // Вызовы методов: java.lang.String.lastIndexOf, java.lang.String.charAt, java.lang.String.substring, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.impl.ICULocaleService$LocaleKey.currentID, com.ibm.icu.impl.ICULocaleService$LocaleKey.fallbackID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFallbackOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICULocaleService$LocaleKey.canonicalID, com.ibm.icu.impl.LocaleUtility.isFallbackOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
