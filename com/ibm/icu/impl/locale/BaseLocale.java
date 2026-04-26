package com.ibm.icu.impl.locale;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/locale/BaseLocale.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class BaseLocale {

    // ========== ПОЛЯ ==========
    private static final boolean JDKIMPL = 0;
    public static final java.lang.String SEP = "_";
    private static final com.ibm.icu.impl.locale.BaseLocale$Cache CACHE;
    public static final com.ibm.icu.impl.locale.BaseLocale ROOT;
    private java.lang.String _language;
    private java.lang.String _script;
    private java.lang.String _region;
    private java.lang.String _variant;
    private volatile transient int _hash;

    // ========== МЕТОДЫ ==========

    private BaseLocale(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 50
        // Строковые константы: "", "", "" и еще 1
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.locale.AsciiUtil.toLowerString, java.lang.String.intern, com.ibm.icu.impl.locale.AsciiUtil.toTitleString, com.ibm.icu.impl.locale.AsciiUtil.toUpperString
        // Доступ к полям: com.ibm.icu.impl.locale.BaseLocale._language, com.ibm.icu.impl.locale.BaseLocale._script, com.ibm.icu.impl.locale.BaseLocale._region, com.ibm.icu.impl.locale.BaseLocale._variant, com.ibm.icu.impl.locale.BaseLocale._hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.locale.BaseLocale getInstance(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.locale.BaseLocale$Key.<init>, com.ibm.icu.impl.locale.BaseLocale$Cache.get
        // Доступ к полям: com.ibm.icu.impl.locale.BaseLocale.CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLanguage() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.locale.BaseLocale._language
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getScript() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.locale.BaseLocale._script
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRegion() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.locale.BaseLocale._region
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getVariant() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.locale.BaseLocale._variant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: com.ibm.icu.impl.locale.BaseLocale.hashCode, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.impl.locale.BaseLocale._language, com.ibm.icu.impl.locale.BaseLocale._script, com.ibm.icu.impl.locale.BaseLocale._region, com.ibm.icu.impl.locale.BaseLocale._variant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 87
        // Строковые константы: "language=", ", ", "script=" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.StringBuilder.append, java.lang.StringBuilder.length, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.BaseLocale._language, com.ibm.icu.impl.locale.BaseLocale._script, com.ibm.icu.impl.locale.BaseLocale._region, com.ibm.icu.impl.locale.BaseLocale._variant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 91
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.BaseLocale._hash, com.ibm.icu.impl.locale.BaseLocale._language, com.ibm.icu.impl.locale.BaseLocale._script, com.ibm.icu.impl.locale.BaseLocale._region, com.ibm.icu.impl.locale.BaseLocale._variant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    BaseLocale(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, com.ibm.icu.impl.locale.BaseLocale$1 arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.locale.BaseLocale.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
