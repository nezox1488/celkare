package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/OnStartupTriggeringPolicy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class OnStartupTriggeringPolicy extends org.apache.logging.log4j.core.appender.rolling.AbstractTriggeringPolicy {

    // ========== ПОЛЯ ==========
    private static final long JVM_START_TIME;
    private final long minSize;

    // ========== МЕТОДЫ ==========

    private OnStartupTriggeringPolicy(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.AbstractTriggeringPolicy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.OnStartupTriggeringPolicy.minSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long initStartTime() {
        // Байткод инструкций: 44
        // Строковые константы: "java.lang.management.Managemen...", "getRuntimeMXBean", "java.lang.management.RuntimeMX..." и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.util.Loader.loadSystemClass, java.lang.Class.getMethod, java.lang.reflect.Method.invoke, java.lang.Long.longValue, org.apache.logging.log4j.status.StatusLogger.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void initialize(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getFileTime, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getFileSize, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.setRenameEmptyFiles, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.skipFooter, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.rollover
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.OnStartupTriggeringPolicy.JVM_START_TIME, org.apache.logging.log4j.core.appender.rolling.OnStartupTriggeringPolicy.minSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTriggeringEvent(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "OnStartupTriggeringPolicy"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.rolling.OnStartupTriggeringPolicy createPolicy(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.OnStartupTriggeringPolicy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
