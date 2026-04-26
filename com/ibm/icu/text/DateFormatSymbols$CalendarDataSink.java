package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DateFormatSymbols$CalendarDataSink.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class DateFormatSymbols$CalendarDataSink extends com.ibm.icu.impl.UResource$Sink {

    // ========== ПОЛЯ ==========
    java.util.Map arrays;
    java.util.Map maps;
    java.util.List aliasPathPairs;
    java.lang.String currentCalendarType;
    java.lang.String nextCalendarType;
    private java.util.Set resourcesToVisit;
    private java.lang.String aliasRelativePath;
    private static final java.lang.String CALENDAR_ALIAS_PREFIX = "/LOCALE/calendar/";
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    DateFormatSymbols$CalendarDataSink() {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.UResource$Sink.<init>, java.util.TreeMap.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.arrays, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.maps, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.aliasPathPairs, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.currentCalendarType, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.nextCalendarType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitAllResources() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.resourcesToVisit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void preEnumerate(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.clear
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.currentCalendarType, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.nextCalendarType, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.aliasPathPairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1, boolean arg2) {
        // Байткод инструкций: 264
        // Строковые константы: "AmPmMarkersAbbr", "AmPmMarkers", "%variant" и еще 7
        // Вызовы методов: java.lang.String.isEmpty, java.lang.AssertionError.<init>, com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.toString и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.$assertionsDisabled, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.currentCalendarType, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink$AliasType.GREGORIAN, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink$AliasType.DIFFERENT_CALENDAR, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.aliasRelativePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void processResource(java.lang.String arg0, com.ibm.icu.impl.UResource$Key arg1, com.ibm.icu.impl.UResource$Value arg2) {
        // Байткод инструкций: 166
        // Строковые константы: "%variant", "/", "cyclicNameSets" и еще 3
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Key.endsWith, com.ibm.icu.impl.UResource$Key.toString, com.ibm.icu.impl.UResource$Value.getType и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.maps, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.$assertionsDisabled, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.arrays, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink$AliasType.SAME_CALENDAR, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.aliasPathPairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.text.DateFormatSymbols$CalendarDataSink$AliasType processAliasFromValue(java.lang.String arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 99
        // Строковые константы: "/LOCALE/calendar/", "/LOCALE/calendar/", "/LOCALE/calendar/" и еще 4
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getType, com.ibm.icu.impl.UResource$Value.getAliasString, java.lang.String.startsWith, java.lang.String.length, java.lang.String.indexOf и другие...
        // Доступ к полям: com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.aliasRelativePath, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.currentCalendarType, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink$AliasType.SAME_CALENDAR, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink$AliasType.GREGORIAN, com.ibm.icu.text.DateFormatSymbols$CalendarDataSink.nextCalendarType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
