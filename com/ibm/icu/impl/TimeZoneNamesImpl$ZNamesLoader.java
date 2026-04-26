package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TimeZoneNamesImpl$ZNamesLoader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class TimeZoneNamesImpl$ZNamesLoader extends com.ibm.icu.impl.UResource$Sink {

    // ========== ПОЛЯ ==========
    private java.lang.String[] names;
    private static com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader DUMMY_LOADER;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private TimeZoneNamesImpl$ZNamesLoader() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.UResource$Sink.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void loadMetaZone(com.ibm.icu.impl.ICUResourceBundle arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "meta:"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.loadNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void loadTimeZone(com.ibm.icu.impl.ICUResourceBundle arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.String.replace, com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.loadNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void loadNames(com.ibm.icu.impl.ICUResourceBundle arg0, java.lang.String arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.String.length, com.ibm.icu.impl.ICUResourceBundle.getAllItemsWithFallback
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.$assertionsDisabled, com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.names
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex nameTypeIndexFromKey(com.ibm.icu.impl.UResource$Key arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: com.ibm.icu.impl.UResource$Key.length, com.ibm.icu.impl.UResource$Key.charAt и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex.LONG_GENERIC, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex.LONG_STANDARD, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex.LONG_DAYLIGHT, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex.SHORT_GENERIC, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex.SHORT_STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setNameIfEmpty(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.nameTypeIndexFromKey, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex.ordinal, java.lang.AssertionError.<init>, com.ibm.icu.impl.UResource$Value.getString
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.names, com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1, boolean arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Value.getType, java.lang.AssertionError.<init>, com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.setNameIfEmpty
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String[] getNames() {
        // Байткод инструкций: 66
        // Строковые константы: "???"
        // Вызовы методов: com.ibm.icu.impl.Utility.sameObjects, java.lang.String.equals, java.util.Arrays.copyOfRange и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.names
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.DUMMY_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String[] access$600(com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.getNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    TimeZoneNamesImpl$ZNamesLoader(com.ibm.icu.impl.TimeZoneNamesImpl$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
