package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/BasicDurationFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class BasicDurationFormat extends com.ibm.icu.text.DurationFormat {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -3146984141909457700;
    transient com.ibm.icu.impl.duration.DurationFormatter formatter;
    transient com.ibm.icu.impl.duration.PeriodFormatter pformatter;
    transient com.ibm.icu.impl.duration.PeriodFormatterService pfs;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.duration.BasicDurationFormat getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.duration.BasicDurationFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 44
        // Строковые константы: "Cannot format given Object as ..."
        // Вызовы методов: java.lang.Long.longValue, com.ibm.icu.impl.duration.BasicDurationFormat.formatDurationFromNow, java.lang.StringBuffer.append, com.ibm.icu.impl.duration.BasicDurationFormat.formatDurationFromNowTo, com.ibm.icu.impl.duration.BasicDurationFormat.formatDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public BasicDurationFormat() {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.DurationFormat.<init>, com.ibm.icu.impl.duration.BasicPeriodFormatterService.getInstance, com.ibm.icu.impl.duration.PeriodFormatterService.newDurationFormatterFactory, com.ibm.icu.impl.duration.DurationFormatterFactory.getFormatter, com.ibm.icu.impl.duration.PeriodFormatterService.newPeriodFormatterFactory
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormat.pfs, com.ibm.icu.impl.duration.BasicDurationFormat.formatter, com.ibm.icu.impl.duration.BasicDurationFormat.pformatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicDurationFormat(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.DurationFormat.<init>, com.ibm.icu.impl.duration.BasicPeriodFormatterService.getInstance, com.ibm.icu.impl.duration.PeriodFormatterService.newDurationFormatterFactory, com.ibm.icu.util.ULocale.getName, com.ibm.icu.impl.duration.DurationFormatterFactory.setLocale
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormat.pfs, com.ibm.icu.impl.duration.BasicDurationFormat.formatter, com.ibm.icu.impl.duration.BasicDurationFormat.pformatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String formatDurationFrom(long arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.duration.DurationFormatter.formatDurationFrom
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String formatDurationFromNow(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.duration.DurationFormatter.formatDurationFromNow
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String formatDurationFromNowTo(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.duration.DurationFormatter.formatDurationFromNowTo
        // Доступ к полям: com.ibm.icu.impl.duration.BasicDurationFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String formatDuration(java.lang.Object arg0) {
        // Байткод инструкций: 192
        // Числовые константы: 1000.0
        // Вызовы методов: javax.xml.datatype.Duration.getSign, javax.xml.datatype.Duration.negate, javax.xml.datatype.Duration.isSet, javax.xml.datatype.Duration.getField, java.lang.Number.intValue и другие...
        // Доступ к полям: javax.xml.datatype.DatatypeConstants.YEARS, javax.xml.datatype.DatatypeConstants.MONTHS, javax.xml.datatype.DatatypeConstants.DAYS, javax.xml.datatype.DatatypeConstants.HOURS, javax.xml.datatype.DatatypeConstants.MINUTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
