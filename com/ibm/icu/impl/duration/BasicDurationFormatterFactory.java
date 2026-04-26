package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/BasicDurationFormatterFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class BasicDurationFormatterFactory implements com.ibm.icu.impl.duration.DurationFormatterFactory {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.duration.BasicPeriodFormatterService field45;
    private com.ibm.icu.impl.duration.PeriodFormatter formatter;
    private com.ibm.icu.impl.duration.PeriodBuilder builder;
    private com.ibm.icu.impl.duration.DateFormatter fallback;
    private long fallbackLimit;
    private java.lang.String localeName;
    private java.util.TimeZone timeZone;
    private com.ibm.icu.impl.duration.BasicDurationFormatter field11;

    // ========== МЕТОДЫ ==========

    BasicDurationFormatterFactory(com.ibm.icu.impl.duration.BasicPeriodFormatterService arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.Locale.getDefault, java.util.Locale.toString, java.util.TimeZone.getDefault
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.ps, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.localeName, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.timeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.duration.DurationFormatterFactory setPeriodFormatter(com.ibm.icu.impl.duration.PeriodFormatter arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.reset
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.DurationFormatterFactory setPeriodBuilder(com.ibm.icu.impl.duration.PeriodBuilder arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.reset
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.DurationFormatterFactory setFallback(com.ibm.icu.impl.duration.DateFormatter arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.equals, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.reset
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.fallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.DurationFormatterFactory setFallbackLimit(long arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.reset
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.fallbackLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.DurationFormatterFactory setLocale(java.lang.String arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.String.equals, com.ibm.icu.impl.duration.PeriodBuilder.withLocale, com.ibm.icu.impl.duration.PeriodFormatter.withLocale, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.reset
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.localeName, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.builder, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.DurationFormatterFactory setTimeZone(java.util.TimeZone arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.equals, com.ibm.icu.impl.duration.PeriodBuilder.withTimeZone, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.reset
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.timeZone, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.DurationFormatter getFormatter() {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.duration.DateFormatter.withLocale, com.ibm.icu.impl.duration.DateFormatter.withTimeZone, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.getPeriodFormatter, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.getPeriodBuilder, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.createFormatter
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.f, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.fallback, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.localeName, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.timeZone, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodFormatter getPeriodFormatter() {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodFormatterService.newPeriodFormatterFactory, com.ibm.icu.impl.duration.PeriodFormatterFactory.setLocale, com.ibm.icu.impl.duration.PeriodFormatterFactory.getFormatter
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.formatter, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.ps, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.localeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilder getPeriodBuilder() {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodFormatterService.newPeriodBuilderFactory, com.ibm.icu.impl.duration.PeriodBuilderFactory.setLocale, com.ibm.icu.impl.duration.PeriodBuilderFactory.setTimeZone, com.ibm.icu.impl.duration.PeriodBuilderFactory.getSingleUnitBuilder
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.builder, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.ps, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.localeName, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.timeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.DateFormatter getFallback() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.fallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getFallbackLimit() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.fallback, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.fallbackLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String getLocaleName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.localeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.TimeZone getTimeZone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.timeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.impl.duration.BasicDurationFormatter createFormatter() {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.duration.BasicDurationFormatter.<init>
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.formatter, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.builder, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.fallback, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.fallbackLimit, com.ibm.icu.impl.duration.BasicDurationFormatterFactory.localeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void reset() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormatterFactory.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
