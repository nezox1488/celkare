package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DateIntervalInfo$DateIntervalSink.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class DateIntervalInfo$DateIntervalSink extends com.ibm.icu.impl.UResource$Sink {

    // ========== ПОЛЯ ==========
    private static final java.lang.String ACCEPTED_PATTERN_LETTERS = "GyMdahHms";
    com.ibm.icu.text.DateIntervalInfo dateIntervalInfo;
    java.lang.String nextCalendarType;
    private static final java.lang.String DATE_INTERVAL_PATH_PREFIX;
    private static final java.lang.String DATE_INTERVAL_PATH_SUFFIX;

    // ========== МЕТОДЫ ==========

    public DateIntervalInfo$DateIntervalSink(com.ibm.icu.text.DateIntervalInfo arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.UResource$Sink.<init>
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo$DateIntervalSink.dateIntervalInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1, boolean arg2) {
        // Байткод инструкций: 64
        // Вызовы методов: com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.text.DateIntervalInfo.access$000, com.ibm.icu.impl.UResource$Key.contentEquals, com.ibm.icu.impl.UResource$Value.getType и другие...
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo$DateIntervalSink.nextCalendarType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void processSkeletonTable(com.ibm.icu.impl.UResource$Key arg0, com.ibm.icu.impl.UResource$Value arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.impl.UResource$Key.toString, com.ibm.icu.impl.UResource$Value.getTable, com.ibm.icu.impl.UResource$Table.getKeyAndValue, com.ibm.icu.impl.UResource$Value.getType, com.ibm.icu.text.DateIntervalInfo$DateIntervalSink.validateAndProcessPatternLetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getAndResetNextCalendarType() {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo$DateIntervalSink.nextCalendarType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getCalendarTypeFromPath(java.lang.String arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Malformed 'intervalFormat' ali..."
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.endsWith, java.lang.String.length, java.lang.String.substring, java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo$DateIntervalSink.DATE_INTERVAL_PATH_PREFIX, com.ibm.icu.text.DateIntervalInfo$DateIntervalSink.DATE_INTERVAL_PATH_SUFFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.CharSequence validateAndProcessPatternLetter(java.lang.CharSequence arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "GyMdahHms"
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, java.lang.String.indexOf, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo.CALENDAR_FIELD_TO_PATTERN_LETTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setIntervalPatternIfAbsent(java.lang.String arg0, java.lang.String arg1, com.ibm.icu.impl.UResource$Value arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.DateIntervalInfo.access$200, java.util.Map.get, java.util.Map.containsKey, com.ibm.icu.impl.UResource$Value.toString, com.ibm.icu.text.DateIntervalInfo.access$300
        // Доступ к полям: com.ibm.icu.text.DateIntervalInfo$DateIntervalSink.dateIntervalInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
