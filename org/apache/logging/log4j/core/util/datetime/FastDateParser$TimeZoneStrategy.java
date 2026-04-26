package org.apache.logging.log4j.core.util.datetime;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/datetime/FastDateParser$TimeZoneStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class FastDateParser$TimeZoneStrategy extends org.apache.logging.log4j.core.util.datetime.FastDateParser$PatternStrategy {

    // ========== ПОЛЯ ==========
    private static final java.lang.String RFC_822_TIME_ZONE = "[+-]\d{4}";
    private static final java.lang.String GMT_OPTION = "GMT[+-]\d{1,2}:\d{2}";
    private final java.util.Locale locale;
    private final java.util.Map tzNames;
    private static final int ID = 0;

    // ========== МЕТОДЫ ==========

    FastDateParser$TimeZoneStrategy(java.util.Locale arg0) {
        // Байткод инструкций: 139
        // Строковые константы: "((?iu)[+-]\d{4}|GMT[+-]\d{1,2}...", "GMT", ")"
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser$PatternStrategy.<init>, java.util.HashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.util.datetime.FastDateParser.access$800 и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser$TimeZoneStrategy.tzNames, org.apache.logging.log4j.core.util.datetime.FastDateParser$TimeZoneStrategy.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setCalendar(org.apache.logging.log4j.core.util.datetime.FastDateParser arg0, java.util.Calendar arg1, java.lang.String arg2) {
        // Байткод инструкций: 65
        // Строковые константы: "GMT", "GMT"
        // Вызовы методов: java.lang.String.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.TimeZone.getTimeZone и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser$TimeZoneStrategy.tzNames, org.apache.logging.log4j.core.util.datetime.FastDateParser$TimeZoneStrategy.locale, org.apache.logging.log4j.core.util.datetime.FastDateParser$TimeZoneStrategy$TzInfo.dstOffset, org.apache.logging.log4j.core.util.datetime.FastDateParser$TimeZoneStrategy$TzInfo.zone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
