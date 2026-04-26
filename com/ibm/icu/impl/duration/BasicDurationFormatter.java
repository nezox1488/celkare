package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/BasicDurationFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class BasicDurationFormatter implements com.ibm.icu.impl.duration.DurationFormatter {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.duration.PeriodFormatter formatter;
    private com.ibm.icu.impl.duration.PeriodBuilder builder;
    private com.ibm.icu.impl.duration.DateFormatter fallback;
    private long fallbackLimit;
    private java.lang.String localeName;
    private java.util.TimeZone timeZone;

    // ========== МЕТОДЫ ==========

    public BasicDurationFormatter(com.ibm.icu.impl.duration.PeriodFormatter arg0, com.ibm.icu.impl.duration.PeriodBuilder arg1, com.ibm.icu.impl.duration.DateFormatter arg2, long arg3) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatter.formatter, com.ibm.icu.impl.duration.BasicDurationFormatter.builder, com.ibm.icu.impl.duration.BasicDurationFormatter.fallback, com.ibm.icu.impl.duration.BasicDurationFormatter.fallbackLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected BasicDurationFormatter(com.ibm.icu.impl.duration.PeriodFormatter arg0, com.ibm.icu.impl.duration.PeriodBuilder arg1, com.ibm.icu.impl.duration.DateFormatter arg2, long arg3, java.lang.String arg4, java.util.TimeZone arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatter.formatter, com.ibm.icu.impl.duration.BasicDurationFormatter.builder, com.ibm.icu.impl.duration.BasicDurationFormatter.fallback, com.ibm.icu.impl.duration.BasicDurationFormatter.fallbackLimit, com.ibm.icu.impl.duration.BasicDurationFormatter.localeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String formatDurationFromNowTo(java.util.Date arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.System.currentTimeMillis, java.util.Date.getTime, com.ibm.icu.impl.duration.BasicDurationFormatter.formatDurationFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String formatDurationFromNow(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.System.currentTimeMillis, com.ibm.icu.impl.duration.BasicDurationFormatter.formatDurationFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String formatDurationFrom(long arg0, long arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.impl.duration.BasicDurationFormatter.doFallback, com.ibm.icu.impl.duration.BasicDurationFormatter.doBuild, com.ibm.icu.impl.duration.BasicDurationFormatter.doFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.DurationFormatter withLocale(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.String.equals, com.ibm.icu.impl.duration.PeriodFormatter.withLocale, com.ibm.icu.impl.duration.PeriodBuilder.withLocale, com.ibm.icu.impl.duration.DateFormatter.withLocale, com.ibm.icu.impl.duration.BasicDurationFormatter.<init>
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatter.localeName, com.ibm.icu.impl.duration.BasicDurationFormatter.formatter, com.ibm.icu.impl.duration.BasicDurationFormatter.builder, com.ibm.icu.impl.duration.BasicDurationFormatter.fallback, com.ibm.icu.impl.duration.BasicDurationFormatter.fallbackLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.DurationFormatter withTimeZone(java.util.TimeZone arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.equals, com.ibm.icu.impl.duration.PeriodBuilder.withTimeZone, com.ibm.icu.impl.duration.DateFormatter.withTimeZone, com.ibm.icu.impl.duration.BasicDurationFormatter.<init>
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatter.timeZone, com.ibm.icu.impl.duration.BasicDurationFormatter.builder, com.ibm.icu.impl.duration.BasicDurationFormatter.fallback, com.ibm.icu.impl.duration.BasicDurationFormatter.formatter, com.ibm.icu.impl.duration.BasicDurationFormatter.fallbackLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String doFallback(long arg0, long arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Math.abs, com.ibm.icu.impl.duration.DateFormatter.format
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatter.fallback, com.ibm.icu.impl.duration.BasicDurationFormatter.fallbackLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.impl.duration.Period doBuild(long arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.duration.PeriodBuilder.createWithReferenceDate
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatter.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String doFormat(com.ibm.icu.impl.duration.Period arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "period is not set"
        // Вызовы методов: com.ibm.icu.impl.duration.Period.isSet, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.duration.PeriodFormatter.format
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatter.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
