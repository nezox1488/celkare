package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/CompositeTriggeringPolicy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CompositeTriggeringPolicy extends org.apache.logging.log4j.core.appender.rolling.AbstractTriggeringPolicy {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy[] triggeringPolicies;

    // ========== МЕТОДЫ ==========

    private CompositeTriggeringPolicy(org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.AbstractTriggeringPolicy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CompositeTriggeringPolicy.triggeringPolicies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy[] getTriggeringPolicies() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CompositeTriggeringPolicy.triggeringPolicies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void initialize(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy.initialize
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CompositeTriggeringPolicy.triggeringPolicies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTriggeringEvent(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy.isTriggeringEvent
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CompositeTriggeringPolicy.triggeringPolicies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.core.appender.rolling.CompositeTriggeringPolicy createPolicy(org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.CompositeTriggeringPolicy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.CompositeTriggeringPolicy.setStopping, org.apache.logging.log4j.core.LifeCycle2.stop, org.apache.logging.log4j.core.LifeCycle.stop, org.apache.logging.log4j.core.appender.rolling.CompositeTriggeringPolicy.setStopped и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CompositeTriggeringPolicy.triggeringPolicies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "CompositeTriggeringPolicy(poli...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.CompositeTriggeringPolicy.triggeringPolicies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
