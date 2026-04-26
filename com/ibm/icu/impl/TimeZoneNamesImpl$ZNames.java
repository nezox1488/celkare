package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TimeZoneNamesImpl$ZNames.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TimeZoneNamesImpl$ZNames {

    // ========== ПОЛЯ ==========
    public static final int NUM_NAME_TYPES = 7;
    static final com.ibm.icu.impl.TimeZoneNamesImpl$ZNames EMPTY_ZNAMES;
    private static final int EX_LOC_INDEX;
    private java.lang.String[] _names;
    private boolean didAddIntoTrie;

    // ========== МЕТОДЫ ==========

    private static int getNameTypeIndex(com.ibm.icu.text.TimeZoneNames$NameType arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "No NameTypeIndex match for "
        // Вызовы методов: com.ibm.icu.text.TimeZoneNames$NameType.ordinal, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex.ordinal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$1.$SwitchMap$com$ibm$icu$text$TimeZoneNames$NameType, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex.EXEMPLAR_LOCATION, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex.LONG_GENERIC, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex.LONG_STANDARD, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex.LONG_DAYLIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static com.ibm.icu.text.TimeZoneNames$NameType getNameType(int arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "No NameType match for "
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex.ordinal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$1.$SwitchMap$com$ibm$icu$impl$TimeZoneNamesImpl$ZNames$NameTypeIndex, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames$NameTypeIndex.values, com.ibm.icu.text.TimeZoneNames$NameType.EXEMPLAR_LOCATION, com.ibm.icu.text.TimeZoneNames$NameType.LONG_GENERIC, com.ibm.icu.text.TimeZoneNames$NameType.LONG_STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected TimeZoneNamesImpl$ZNames(java.lang.String[] arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZNames._names, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.didAddIntoTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.TimeZoneNamesImpl$ZNames createMetaZoneAndPutInCache(java.util.Map arg0, java.lang.String[] arg1, java.lang.String arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.String.intern, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.<init>, java.util.Map.put
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.EMPTY_ZNAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.TimeZoneNamesImpl$ZNames createTimeZoneAndPutInCache(java.util.Map arg0, java.lang.String[] arg1, java.lang.String arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl.getDefaultExemplarLocationName, java.lang.String.intern, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.<init>, java.util.Map.put
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.EX_LOC_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName(com.ibm.icu.text.TimeZoneNames$NameType arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.getNameTypeIndex
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZNames._names
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addAsMetaZoneIntoTrie(java.lang.String arg0, com.ibm.icu.impl.TextTrieMap arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.addNamesIntoTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addAsTimeZoneIntoTrie(java.lang.String arg0, com.ibm.icu.impl.TextTrieMap arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.addNamesIntoTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addNamesIntoTrie(java.lang.String arg0, java.lang.String arg1, com.ibm.icu.impl.TextTrieMap arg2) {
        // Байткод инструкций: 52
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl$NameInfo.<init>, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.getNameType, com.ibm.icu.impl.TextTrieMap.put и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZNames._names, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.didAddIntoTrie, com.ibm.icu.impl.TimeZoneNamesImpl$NameInfo.mzID, com.ibm.icu.impl.TimeZoneNamesImpl$NameInfo.tzID, com.ibm.icu.impl.TimeZoneNamesImpl$NameInfo.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
