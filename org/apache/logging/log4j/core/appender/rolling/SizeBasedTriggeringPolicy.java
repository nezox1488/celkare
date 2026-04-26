package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/SizeBasedTriggeringPolicy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SizeBasedTriggeringPolicy extends org.apache.logging.log4j.core.appender.rolling.AbstractTriggeringPolicy {

    // ========== ПОЛЯ ==========
    private static final long MAX_FILE_SIZE = 10485760;
    private final long maxFileSize;
    private org.apache.logging.log4j.core.appender.rolling.RollingFileManager manager;

    // ========== МЕТОДЫ ==========

    protected SizeBasedTriggeringPolicy() {
        // Байткод инструкций: 6
        // Числовые константы: 10485760
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.AbstractTriggeringPolicy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.SizeBasedTriggeringPolicy.maxFileSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SizeBasedTriggeringPolicy(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.AbstractTriggeringPolicy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.SizeBasedTriggeringPolicy.maxFileSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getMaxFileSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.SizeBasedTriggeringPolicy.maxFileSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void initialize(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.SizeBasedTriggeringPolicy.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTriggeringEvent(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getFileSize, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getPatternProcessor, org.apache.logging.log4j.core.appender.rolling.PatternProcessor.updateTime
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.SizeBasedTriggeringPolicy.manager, org.apache.logging.log4j.core.appender.rolling.SizeBasedTriggeringPolicy.maxFileSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "SizeBasedTriggeringPolicy(size..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.SizeBasedTriggeringPolicy.maxFileSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.rolling.SizeBasedTriggeringPolicy createPolicy(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Числовые константы: 10485760, 10485760
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.FileSize.parse, org.apache.logging.log4j.core.appender.rolling.SizeBasedTriggeringPolicy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
