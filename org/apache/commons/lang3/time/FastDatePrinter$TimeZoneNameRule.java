package org.apache.commons.lang3.time;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/time/FastDatePrinter$TimeZoneNameRule.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class FastDatePrinter$TimeZoneNameRule implements org.apache.commons.lang3.time.FastDatePrinter$Rule {

    // ========== ПОЛЯ ==========
    private final java.util.Locale mLocale;
    private final int mStyle;
    private final java.lang.String mStandard;
    private final java.lang.String mDaylight;

    // ========== МЕТОДЫ ==========

    FastDatePrinter$TimeZoneNameRule(java.util.TimeZone arg0, java.util.Locale arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.lang3.time.FastDatePrinter.getTimeZoneDisplay
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter$TimeZoneNameRule.mLocale, org.apache.commons.lang3.time.FastDatePrinter$TimeZoneNameRule.mStyle, org.apache.commons.lang3.time.FastDatePrinter$TimeZoneNameRule.mStandard, org.apache.commons.lang3.time.FastDatePrinter$TimeZoneNameRule.mDaylight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int estimateLength() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.length, java.lang.Math.max
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter$TimeZoneNameRule.mStandard, org.apache.commons.lang3.time.FastDatePrinter$TimeZoneNameRule.mDaylight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void appendTo(java.lang.Appendable arg0, java.util.Calendar arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Calendar.getTimeZone, java.util.Calendar.get, org.apache.commons.lang3.time.FastDatePrinter.getTimeZoneDisplay, java.lang.Appendable.append
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter$TimeZoneNameRule.mStyle, org.apache.commons.lang3.time.FastDatePrinter$TimeZoneNameRule.mLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
