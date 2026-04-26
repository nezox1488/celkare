package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/DatePatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class DatePatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter implements org.apache.logging.log4j.core.pattern.ArrayPatternConverter {

    // ========== ПОЛЯ ==========
    private static final java.lang.String UNIX_FORMAT = "UNIX";
    private static final java.lang.String UNIX_MILLIS_FORMAT = "UNIX_MILLIS";
    private final java.lang.String[] options;
    private final java.lang.ThreadLocal threadLocalFormatter;
    private final java.util.concurrent.atomic.AtomicReference cachedTime;
    private final org.apache.logging.log4j.core.pattern.DatePatternConverter$Formatter formatter;

    // ========== МЕТОДЫ ==========

    private DatePatternConverter(java.lang.String[] arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "Date", "date"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>, java.lang.ThreadLocal.<init>, java.util.Arrays.copyOf, org.apache.logging.log4j.core.pattern.DatePatternConverter.createFormatter, java.lang.System.currentTimeMillis
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter.threadLocalFormatter, org.apache.logging.log4j.core.pattern.DatePatternConverter.options, org.apache.logging.log4j.core.pattern.DatePatternConverter.formatter, org.apache.logging.log4j.core.pattern.DatePatternConverter.cachedTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.logging.log4j.core.pattern.DatePatternConverter$Formatter createFormatter(java.lang.String[] arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.createIfSupported, org.apache.logging.log4j.core.pattern.DatePatternConverter.createFixedFormatter, org.apache.logging.log4j.core.pattern.DatePatternConverter.createNonFixedFormatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.pattern.DatePatternConverter newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.pattern.DatePatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.pattern.DatePatternConverter$Formatter createFixedFormatter(org.apache.logging.log4j.core.util.datetime.FixedDateFormat arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.pattern.DatePatternConverter$FixedFormatter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.pattern.DatePatternConverter$Formatter createNonFixedFormatter(java.lang.String[] arg0) {
        // Байткод инструкций: 97
        // Строковые константы: "options array must have at lea...", "UNIX", "UNIX_MILLIS" и еще 1
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.IllegalArgumentException.<init>, java.lang.String.equals, org.apache.logging.log4j.core.pattern.DatePatternConverter$UnixFormatter.<init>, org.apache.logging.log4j.core.pattern.DatePatternConverter$UnixMillisFormatter.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter.LOGGER, org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(java.util.Date arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Date.getTime, org.apache.logging.log4j.core.pattern.DatePatternConverter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getTimeMillis, org.apache.logging.log4j.core.pattern.DatePatternConverter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void format(long arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.pattern.DatePatternConverter.formatWithoutAllocation, org.apache.logging.log4j.core.pattern.DatePatternConverter.formatWithoutThreadLocals
        // Доступ к полям: org.apache.logging.log4j.core.util.Constants.ENABLE_THREADLOCALS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void formatWithoutAllocation(long arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.pattern.DatePatternConverter.getThreadLocalFormatter, org.apache.logging.log4j.core.pattern.DatePatternConverter$Formatter.formatToBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.logging.log4j.core.pattern.DatePatternConverter$Formatter getThreadLocalFormatter() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.core.pattern.DatePatternConverter.createFormatter, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter.threadLocalFormatter, org.apache.logging.log4j.core.pattern.DatePatternConverter.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void formatWithoutThreadLocals(long arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get, org.apache.logging.log4j.core.pattern.DatePatternConverter$CachedTime.<init>, java.util.concurrent.atomic.AtomicReference.compareAndSet, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter.cachedTime, org.apache.logging.log4j.core.pattern.DatePatternConverter$CachedTime.timestampMillis, org.apache.logging.log4j.core.pattern.DatePatternConverter$CachedTime.formatted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void format(java.lang.Object arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.pattern.DatePatternConverter.format, org.apache.logging.log4j.core.pattern.LogEventPatternConverter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void format(java.lang.StringBuilder arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.pattern.DatePatternConverter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPattern() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.pattern.DatePatternConverter$Formatter.toPattern
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.core.pattern.DatePatternConverter$Formatter access$100(org.apache.logging.log4j.core.pattern.DatePatternConverter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.pattern.DatePatternConverter.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
