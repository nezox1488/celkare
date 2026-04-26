package com.ibm.icu.impl.locale;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/locale/LocaleDistance$Data.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class LocaleDistance$Data {

    // ========== ПОЛЯ ==========
    public byte[] trie;
    public byte[] regionToPartitionsIndex;
    public java.lang.String[] partitionArrays;
    public java.util.Set paradigmLSRs;
    public int[] distances;

    // ========== МЕТОДЫ ==========

    public LocaleDistance$Data(byte[] arg0, byte[] arg1, java.lang.String[] arg2, java.util.Set arg3, int[] arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance$Data.trie, com.ibm.icu.impl.locale.LocaleDistance$Data.regionToPartitionsIndex, com.ibm.icu.impl.locale.LocaleDistance$Data.partitionArrays, com.ibm.icu.impl.locale.LocaleDistance$Data.paradigmLSRs, com.ibm.icu.impl.locale.LocaleDistance$Data.distances
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.ibm.icu.impl.UResource$Value getValue(com.ibm.icu.impl.UResource$Table arg0, java.lang.String arg1, com.ibm.icu.impl.UResource$Value arg2) {
        // Байткод инструкций: 22
        // Строковые константы: "langInfo.res missing data", "", "match/"
        // Вызовы методов: com.ibm.icu.impl.UResource$Table.findValue, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.MissingResourceException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.locale.LocaleDistance$Data load() throws java.util.MissingResourceException {
        // Байткод инструкций: 136
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "langInfo", "match" и еще 11
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getBundleInstance, com.ibm.icu.impl.ICUResourceBundle.getValueWithFallback, com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.locale.LocaleDistance$Data.getValue, com.ibm.icu.impl.UResource$Value.getBinary и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER, com.ibm.icu.impl.ICUResourceBundle$OpenType.DIRECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.equals, java.util.Arrays.equals, java.util.Set.equals и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleDistance$Data.trie, com.ibm.icu.impl.locale.LocaleDistance$Data.regionToPartitionsIndex, com.ibm.icu.impl.locale.LocaleDistance$Data.partitionArrays, com.ibm.icu.impl.locale.LocaleDistance$Data.paradigmLSRs, com.ibm.icu.impl.locale.LocaleDistance$Data.distances
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
