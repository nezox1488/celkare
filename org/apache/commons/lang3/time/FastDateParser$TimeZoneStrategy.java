package org.apache.commons.lang3.time;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/time/FastDateParser$TimeZoneStrategy.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class FastDateParser$TimeZoneStrategy extends org.apache.commons.lang3.time.FastDateParser$PatternStrategy {

    // ========== ПОЛЯ ==========
    private static final java.lang.String RFC_822_TIME_ZONE = "[+-]\d{4}";
    private static final java.lang.String GMT_OPTION = "GMT[+-]\d{1,2}:\d{2}";
    private final java.util.Locale locale;
    private final java.util.Map tzNames;
    private static final int ID = 0;

    // ========== МЕТОДЫ ==========

    FastDateParser$TimeZoneStrategy(java.util.Locale arg0) {
        // Байткод инструкций: 135
        // Строковые константы: "((?iu)[+-]\d{4}|GMT[+-]\d{1,2}...", "GMT", ")"
        // Вызовы методов: org.apache.commons.lang3.time.FastDateParser$PatternStrategy.<init>, java.util.HashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.lang3.time.FastDateParser.access$700 и другие...
        // Доступ к полям: org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy.tzNames, org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setCalendar(org.apache.commons.lang3.time.FastDateParser arg0, java.util.Calendar arg1, java.lang.String arg2) {
        // Байткод инструкций: 65
        // Строковые константы: "GMT", "GMT"
        // Вызовы методов: java.lang.String.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.TimeZone.getTimeZone и другие...
        // Доступ к полям: org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy.tzNames, org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy.locale, org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy$TzInfo.dstOffset, org.apache.commons.lang3.time.FastDateParser$TimeZoneStrategy$TzInfo.zone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
