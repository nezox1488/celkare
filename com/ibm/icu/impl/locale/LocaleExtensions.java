package com.ibm.icu.impl.locale;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/locale/LocaleExtensions.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LocaleExtensions {

    // ========== ПОЛЯ ==========
    private java.util.SortedMap _map;
    private java.lang.String _id;
    private static final java.util.SortedMap EMPTY_MAP;
    public static final com.ibm.icu.impl.locale.LocaleExtensions EMPTY_EXTENSIONS;
    public static final com.ibm.icu.impl.locale.LocaleExtensions CALENDAR_JAPANESE;
    public static final com.ibm.icu.impl.locale.LocaleExtensions NUMBER_THAI;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private LocaleExtensions() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LocaleExtensions(java.util.Map arg0, java.util.Set arg1, java.util.Map arg2) {
        // Байткод инструкций: 207
        // Строковые константы: "", ""
        // Вызовы методов: java.lang.Object.<init>, java.util.Map.size, java.util.Set.size, java.util.TreeMap.<init>, java.util.Map.entrySet и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleExtensions.EMPTY_MAP, com.ibm.icu.impl.locale.LocaleExtensions._map, com.ibm.icu.impl.locale.LocaleExtensions._id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getKeys() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.SortedMap.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleExtensions._map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.locale.Extension getExtension(java.lang.Character arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Character.charValue, com.ibm.icu.impl.locale.AsciiUtil.toLower, java.lang.Character.valueOf, java.util.SortedMap.get
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleExtensions._map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getExtensionValue(java.lang.Character arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Character.charValue, com.ibm.icu.impl.locale.AsciiUtil.toLower, java.lang.Character.valueOf, java.util.SortedMap.get, com.ibm.icu.impl.locale.Extension.getValue
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleExtensions._map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getUnicodeLocaleAttributes() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Character.valueOf, java.util.SortedMap.get, java.util.Collections.emptySet, java.lang.AssertionError.<init>, com.ibm.icu.impl.locale.UnicodeLocaleExtension.getUnicodeLocaleAttributes
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleExtensions._map, com.ibm.icu.impl.locale.LocaleExtensions.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getUnicodeLocaleKeys() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Character.valueOf, java.util.SortedMap.get, java.util.Collections.emptySet, java.lang.AssertionError.<init>, com.ibm.icu.impl.locale.UnicodeLocaleExtension.getUnicodeLocaleKeys
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleExtensions._map, com.ibm.icu.impl.locale.LocaleExtensions.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUnicodeLocaleType(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Character.valueOf, java.util.SortedMap.get, java.lang.AssertionError.<init>, com.ibm.icu.impl.locale.AsciiUtil.toLowerString, com.ibm.icu.impl.locale.UnicodeLocaleExtension.getUnicodeLocaleType
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleExtensions._map, com.ibm.icu.impl.locale.LocaleExtensions.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.SortedMap.isEmpty
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleExtensions._map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isValidKey(char arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.locale.LanguageTag.isExtensionSingletonChar, com.ibm.icu.impl.locale.LanguageTag.isPrivateusePrefixChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isValidUnicodeLocaleKey(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.locale.UnicodeLocaleExtension.isKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String toID(java.util.SortedMap arg0) {
        // Байткод инструкций: 67
        // Строковые константы: "-", "-"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.SortedMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleExtensions._id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getID() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleExtensions._id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleExtensions._id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleExtensions._id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
