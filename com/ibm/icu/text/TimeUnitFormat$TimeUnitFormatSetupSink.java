package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/TimeUnitFormat$TimeUnitFormatSetupSink.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class TimeUnitFormat$TimeUnitFormatSetupSink extends com.ibm.icu.impl.UResource$Sink {

    // ========== ПОЛЯ ==========
    java.util.Map timeUnitToCountToPatterns;
    int style;
    java.util.Set pluralKeywords;
    com.ibm.icu.util.ULocale locale;
    boolean beenHere;

    // ========== МЕТОДЫ ==========

    TimeUnitFormat$TimeUnitFormatSetupSink(java.util.Map arg0, int arg1, java.util.Set arg2, com.ibm.icu.util.ULocale arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.impl.UResource$Sink.<init>
        // Доступ к полям: com.ibm.icu.text.TimeUnitFormat$TimeUnitFormatSetupSink.timeUnitToCountToPatterns, com.ibm.icu.text.TimeUnitFormat$TimeUnitFormatSetupSink.style, com.ibm.icu.text.TimeUnitFormat$TimeUnitFormatSetupSink.pluralKeywords, com.ibm.icu.text.TimeUnitFormat$TimeUnitFormatSetupSink.locale, com.ibm.icu.text.TimeUnitFormat$TimeUnitFormatSetupSink.beenHere
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1, boolean arg2) {
        // Байткод инструкций: 165
        // Строковые константы: "year", "month", "day" и еще 4
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.toString, java.lang.String.equals, java.util.Map.get и другие...
        // Доступ к полям: com.ibm.icu.text.TimeUnitFormat$TimeUnitFormatSetupSink.beenHere, com.ibm.icu.util.TimeUnit.YEAR, com.ibm.icu.util.TimeUnit.MONTH, com.ibm.icu.util.TimeUnit.DAY, com.ibm.icu.util.TimeUnit.HOUR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
