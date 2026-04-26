package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TimeZoneNamesImpl$ZoneStringsLoader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class TimeZoneNamesImpl$ZoneStringsLoader extends com.ibm.icu.impl.UResource$Sink {

    // ========== ПОЛЯ ==========
    private static final int INITIAL_NUM_ZONES = 300;
    private java.util.HashMap keyToLoader;
    private java.lang.StringBuilder field62;
    static final boolean $assertionsDisabled;
    final com.ibm.icu.impl.TimeZoneNamesImpl this$0;

    // ========== МЕТОДЫ ==========

    private TimeZoneNamesImpl$ZoneStringsLoader(com.ibm.icu.impl.TimeZoneNamesImpl arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.impl.UResource$Sink.<init>, java.util.HashMap.<init>, java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.this$0, com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.keyToLoader, com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.sb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void load() {
        // Байткод инструкций: 66
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl.access$300, com.ibm.icu.impl.ICUResourceBundle.getAllItemsWithFallback, java.util.HashMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.this$0, com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.keyToLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1, boolean arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Value.isNoInheritanceMarker, java.lang.AssertionError.<init>, com.ibm.icu.impl.UResource$Value.getType
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void consumeNamesTable(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1, boolean arg2) {
        // Байткод инструкций: 75
        // Вызовы методов: java.util.HashMap.get, com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.isMetaZone, com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.mzIDFromKey, com.ibm.icu.impl.TimeZoneNamesImpl.access$500, java.util.concurrent.ConcurrentHashMap.containsKey и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.keyToLoader, com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.ibm.icu.impl.UResource$Key createKey(com.ibm.icu.impl.UResource$Key arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.UResource$Key.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isMetaZone(com.ibm.icu.impl.UResource$Key arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "meta:"
        // Вызовы методов: com.ibm.icu.impl.UResource$Key.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String mzIDFromKey(com.ibm.icu.impl.UResource$Key arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "meta:"
        // Вызовы методов: java.lang.StringBuilder.setLength, java.lang.String.length, com.ibm.icu.impl.UResource$Key.length, com.ibm.icu.impl.UResource$Key.charAt, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.sb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String tzIDFromKey(com.ibm.icu.impl.UResource$Key arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.StringBuilder.setLength, com.ibm.icu.impl.UResource$Key.length, com.ibm.icu.impl.UResource$Key.charAt, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.sb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    TimeZoneNamesImpl$ZoneStringsLoader(com.ibm.icu.impl.TimeZoneNamesImpl arg0, com.ibm.icu.impl.TimeZoneNamesImpl$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
