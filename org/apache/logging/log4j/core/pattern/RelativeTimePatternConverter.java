package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/RelativeTimePatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RelativeTimePatternConverter extends org.apache.logging.log4j.core.pattern.LogEventPatternConverter {

    // ========== ПОЛЯ ==========
    private final long startTime;

    // ========== МЕТОДЫ ==========

    public RelativeTimePatternConverter() {
        // Байткод инструкций: 9
        // Строковые константы: "Time", "time"
        // Вызовы методов: org.apache.logging.log4j.core.pattern.LogEventPatternConverter.<init>, java.lang.management.ManagementFactory.getRuntimeMXBean, java.lang.management.RuntimeMXBean.getStartTime
        // Доступ к полям: org.apache.logging.log4j.core.pattern.RelativeTimePatternConverter.startTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.pattern.RelativeTimePatternConverter newInstance(java.lang.String[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.pattern.RelativeTimePatternConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void format(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getTimeMillis, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.pattern.RelativeTimePatternConverter.startTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
