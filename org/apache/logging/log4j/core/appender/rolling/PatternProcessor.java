package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/PatternProcessor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PatternProcessor {

    // ========== ПОЛЯ ==========
    protected static final org.apache.logging.log4j.Logger LOGGER;
    private static final java.lang.String KEY = "FileConverter";
    private static final char YEAR_CHAR = 121;
    private static final char MONTH_CHAR = 77;
    private static final char[] WEEK_CHARS;
    private static final char[] DAY_CHARS;
    private static final char[] HOUR_CHARS;
    private static final char MINUTE_CHAR = 109;
    private static final char SECOND_CHAR = 115;
    private static final char MILLIS_CHAR = 83;
    private final org.apache.logging.log4j.core.pattern.ArrayPatternConverter[] patternConverters;
    private final org.apache.logging.log4j.core.pattern.FormattingInfo[] patternFields;
    private long prevFileTime;
    private long nextFileTime;
    private long currentFileTime;
    private org.apache.logging.log4j.core.appender.rolling.RolloverFrequency frequency;
    private final java.lang.String pattern;

    // ========== МЕТОДЫ ==========

    public java.lang.String getPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public PatternProcessor(java.lang.String arg0) {
        // Байткод инструкций: 89
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.createPatternParser, java.util.ArrayList.<init>, org.apache.logging.log4j.core.pattern.PatternParser.parse, java.util.List.size и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.prevFileTime, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.nextFileTime, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.currentFileTime, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.frequency, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getCurrentFileTime() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.currentFileTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setCurrentFileTime(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.currentFileTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getPrevFileTime() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.prevFileTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setPrevFileTime(long arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "Setting prev file time to {}"
        // Вызовы методов: java.util.Date.<init>, org.apache.logging.log4j.Logger.debug
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.LOGGER, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.prevFileTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getNextTime(long arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 290
        // Строковые константы: "Pattern does not contain a dat..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.util.Calendar.getInstance, java.util.Calendar.setTimeInMillis, java.util.Calendar.setMinimalDaysInFirstWeek, java.util.Calendar.get и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.nextFileTime, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.prevFileTime, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.frequency, org.apache.logging.log4j.core.appender.rolling.RolloverFrequency.ANNUALLY, org.apache.logging.log4j.core.appender.rolling.RolloverFrequency.MONTHLY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void updateTime() {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.nextFileTime, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.prevFileTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long debugGetNextTime(long arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "PatternProcessor.getNextTime r..."
        // Вызовы методов: org.apache.logging.log4j.Logger.isTraceEnabled, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.format, java.lang.System.currentTimeMillis, org.apache.logging.log4j.Logger.trace
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.LOGGER, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.nextFileTime, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.prevFileTime, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.frequency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private java.lang.String format(long arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "yyyy/MM/dd-HH:mm:ss.SSS"
        // Вызовы методов: java.text.SimpleDateFormat.<init>, java.util.Date.<init>, java.text.SimpleDateFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void increment(java.util.Calendar arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Calendar.get, java.util.Calendar.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void formatFileName(java.lang.StringBuilder arg0, boolean arg1, java.lang.Object arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.System.currentTimeMillis, java.util.Date.<init>, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.formatFileName
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.currentFileTime, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.prevFileTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void formatFileName(org.apache.logging.log4j.core.lookup.StrSubstitutor arg0, java.lang.StringBuilder arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.formatFileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void formatFileName(org.apache.logging.log4j.core.lookup.StrSubstitutor arg0, java.lang.StringBuilder arg1, boolean arg2, java.lang.Object arg3) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.System.currentTimeMillis, java.util.Date.<init>, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.formatFileName, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.<init>, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.setTimeMillis и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.currentFileTime, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.prevFileTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void formatFileName(java.lang.StringBuilder arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.StringBuilder.length, org.apache.logging.log4j.core.pattern.ArrayPatternConverter.format, org.apache.logging.log4j.core.pattern.FormattingInfo.format
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.patternConverters, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.patternFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.logging.log4j.core.appender.rolling.RolloverFrequency calculateFrequency(java.lang.String arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.patternContains и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RolloverFrequency.EVERY_MILLISECOND, org.apache.logging.log4j.core.appender.rolling.RolloverFrequency.EVERY_SECOND, org.apache.logging.log4j.core.appender.rolling.RolloverFrequency.EVERY_MINUTE, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.HOUR_CHARS, org.apache.logging.log4j.core.appender.rolling.RolloverFrequency.HOURLY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.pattern.PatternParser createPatternParser() {
        // Байткод инструкций: 7
        // Строковые константы: "FileConverter"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PatternParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean patternContains(java.lang.String arg0, char[] arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.patternContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean patternContains(java.lang.String arg0, char arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.String.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.appender.rolling.RolloverFrequency getFrequency() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.frequency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getNextFileTime() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.PatternProcessor.nextFileTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
