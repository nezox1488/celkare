package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TZDBTimeZoneNames.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TZDBTimeZoneNames extends com.ibm.icu.text.TimeZoneNames {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private static final java.util.concurrent.ConcurrentHashMap TZDB_NAMES_MAP;
    private static volatile com.ibm.icu.impl.TextTrieMap TZDB_NAMES_TRIE;
    private static final com.ibm.icu.impl.ICUResourceBundle ZONESTRINGS;
    private com.ibm.icu.util.ULocale _locale;
    private volatile transient java.lang.String _region;

    // ========== МЕТОДЫ ==========

    public TZDBTimeZoneNames(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.TimeZoneNames.<init>
        // Доступ к полям: com.ibm.icu.impl.TZDBTimeZoneNames._locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getAvailableMetaZoneIDs() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl._getAvailableMetaZoneIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getAvailableMetaZoneIDs(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl._getAvailableMetaZoneIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getMetaZoneID(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl._getMetaZoneID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getReferenceZoneID(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl._getReferenceZoneID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getMetaZoneDisplayName(java.lang.String arg0, com.ibm.icu.text.TimeZoneNames$NameType arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.TZDBTimeZoneNames.getMetaZoneNames, com.ibm.icu.impl.TZDBTimeZoneNames$TZDBNames.getName
        // Доступ к полям: com.ibm.icu.text.TimeZoneNames$NameType.SHORT_STANDARD, com.ibm.icu.text.TimeZoneNames$NameType.SHORT_DAYLIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getTimeZoneDisplayName(java.lang.String arg0, com.ibm.icu.text.TimeZoneNames$NameType arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection find(java.lang.CharSequence arg0, int arg1, java.util.EnumSet arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "bad input text or range"
        // Вызовы методов: java.lang.CharSequence.length, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.TZDBTimeZoneNames.prepareFind, com.ibm.icu.impl.TZDBTimeZoneNames.getTargetRegion, com.ibm.icu.impl.TZDBTimeZoneNames$TZDBNameSearchHandler.<init>
        // Доступ к полям: com.ibm.icu.impl.TZDBTimeZoneNames.TZDB_NAMES_TRIE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.impl.TZDBTimeZoneNames$TZDBNames getMetaZoneNames(java.lang.String arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "meta:"
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.TZDBTimeZoneNames$TZDBNames.getInstance
        // Доступ к полям: com.ibm.icu.impl.TZDBTimeZoneNames.TZDB_NAMES_MAP, com.ibm.icu.impl.TZDBTimeZoneNames.ZONESTRINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void prepareFind() {
        // Байткод инструкций: 114
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap.<init>, com.ibm.icu.impl.TimeZoneNamesImpl._getAvailableMetaZoneIDs, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.impl.TZDBTimeZoneNames.TZDB_NAMES_TRIE, com.ibm.icu.text.TimeZoneNames$NameType.SHORT_STANDARD, com.ibm.icu.text.TimeZoneNames$NameType.SHORT_DAYLIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getTargetRegion() {
        // Байткод инструкций: 30
        // Строковые константы: "001"
        // Вызовы методов: com.ibm.icu.util.ULocale.getCountry, java.lang.String.length, com.ibm.icu.util.ULocale.addLikelySubtags
        // Доступ к полям: com.ibm.icu.impl.TZDBTimeZoneNames._region, com.ibm.icu.impl.TZDBTimeZoneNames._locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
