package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/TimeBasedTriggeringPolicy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class TimeBasedTriggeringPolicy extends org.apache.logging.log4j.core.appender.rolling.AbstractTriggeringPolicy {

    // ========== ПОЛЯ ==========
    private long nextRolloverMillis;
    private final int interval;
    private final boolean modulate;
    private org.apache.logging.log4j.core.appender.rolling.RollingFileManager manager;

    // ========== МЕТОДЫ ==========

    private TimeBasedTriggeringPolicy(int arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.AbstractTriggeringPolicy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.interval, org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.modulate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getInterval() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.interval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getNextRolloverMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.nextRolloverMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void initialize(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getPatternProcessor, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getFileTime, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.getNextTime
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.manager, org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.interval, org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.modulate, org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.nextRolloverMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTriggeringEvent(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getFileSize, org.apache.logging.log4j.core.LogEvent.getTimeMillis, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getPatternProcessor, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.getNextTime
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.manager, org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.nextRolloverMillis, org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.interval, org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.modulate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy createPolicy(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.util.Integers.parseInt, java.lang.Boolean.parseBoolean, org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "TimeBasedTriggeringPolicy(next...", ", interval=", ", modulate=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.nextRolloverMillis, org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.interval, org.apache.logging.log4j.core.appender.rolling.TimeBasedTriggeringPolicy.modulate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
