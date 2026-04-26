package org.apache.logging.log4j.core.util.datetime;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/datetime/FastDateParser$ISO8601TimeZoneStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class FastDateParser$ISO8601TimeZoneStrategy extends org.apache.logging.log4j.core.util.datetime.FastDateParser$PatternStrategy {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy ISO_8601_1_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy ISO_8601_2_STRATEGY;
    private static final org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy ISO_8601_3_STRATEGY;

    // ========== МЕТОДЫ ==========

    FastDateParser$ISO8601TimeZoneStrategy(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser$PatternStrategy.<init>, org.apache.logging.log4j.core.util.datetime.FastDateParser$ISO8601TimeZoneStrategy.createPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setCalendar(org.apache.logging.log4j.core.util.datetime.FastDateParser arg0, java.util.Calendar arg1, java.lang.String arg2) {
        // Байткод инструкций: 23
        // Строковые константы: "Z", "UTC", "GMT"
        // Вызовы методов: java.lang.String.equals, java.util.TimeZone.getTimeZone, java.util.Calendar.setTimeZone, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy getStrategy(int arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "invalid number of X"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser$ISO8601TimeZoneStrategy.ISO_8601_1_STRATEGY, org.apache.logging.log4j.core.util.datetime.FastDateParser$ISO8601TimeZoneStrategy.ISO_8601_2_STRATEGY, org.apache.logging.log4j.core.util.datetime.FastDateParser$ISO8601TimeZoneStrategy.ISO_8601_3_STRATEGY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.core.util.datetime.FastDateParser$Strategy access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateParser$ISO8601TimeZoneStrategy.ISO_8601_3_STRATEGY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
