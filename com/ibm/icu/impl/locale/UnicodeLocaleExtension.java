package com.ibm.icu.impl.locale;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/locale/UnicodeLocaleExtension.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class UnicodeLocaleExtension extends com.ibm.icu.impl.locale.Extension {

    // ========== ПОЛЯ ==========
    public static final char SINGLETON = 117;
    private static final java.util.SortedSet EMPTY_SORTED_SET;
    private static final java.util.SortedMap EMPTY_SORTED_MAP;
    private java.util.SortedSet _attributes;
    private java.util.SortedMap _keywords;
    public static final com.ibm.icu.impl.locale.UnicodeLocaleExtension CA_JAPANESE;
    public static final com.ibm.icu.impl.locale.UnicodeLocaleExtension NU_THAI;

    // ========== МЕТОДЫ ==========

    private UnicodeLocaleExtension() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.locale.Extension.<init>
        // Доступ к полям: com.ibm.icu.impl.locale.UnicodeLocaleExtension.EMPTY_SORTED_SET, com.ibm.icu.impl.locale.UnicodeLocaleExtension._attributes, com.ibm.icu.impl.locale.UnicodeLocaleExtension.EMPTY_SORTED_MAP, com.ibm.icu.impl.locale.UnicodeLocaleExtension._keywords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    UnicodeLocaleExtension(java.util.SortedSet arg0, java.util.SortedMap arg1) {
        // Байткод инструкций: 99
        // Строковые константы: "-", "-", "-"
        // Вызовы методов: com.ibm.icu.impl.locale.UnicodeLocaleExtension.<init>, java.util.SortedSet.size, java.util.SortedMap.size, java.lang.StringBuilder.<init>, java.util.SortedSet.iterator и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.UnicodeLocaleExtension._attributes, com.ibm.icu.impl.locale.UnicodeLocaleExtension._keywords, com.ibm.icu.impl.locale.UnicodeLocaleExtension._value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getUnicodeLocaleAttributes() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: com.ibm.icu.impl.locale.UnicodeLocaleExtension._attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getUnicodeLocaleKeys() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.SortedMap.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.ibm.icu.impl.locale.UnicodeLocaleExtension._keywords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUnicodeLocaleType(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.SortedMap.get
        // Доступ к полям: com.ibm.icu.impl.locale.UnicodeLocaleExtension._keywords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isSingletonChar(char arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toLower
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAttribute(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.AsciiUtil.isAlphaNumericString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isKey(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.locale.AsciiUtil.isAlphaNumeric, com.ibm.icu.impl.locale.AsciiUtil.isAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isTypeSubtag(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.locale.AsciiUtil.isAlphaNumericString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isType(java.lang.String arg0) {
        // Байткод инструкций: 53
        // Строковые константы: "-"
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring, com.ibm.icu.impl.locale.UnicodeLocaleExtension.isTypeSubtag, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
