package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/LoggerConfigAdmin.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LoggerConfigAdmin implements org.apache.logging.log4j.core.jmx.LoggerConfigAdminMBean {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.LoggerContext loggerContext;
    private final org.apache.logging.log4j.core.config.LoggerConfig loggerConfig;
    private final javax.management.ObjectName objectName;

    // ========== МЕТОДЫ ==========

    public LoggerConfigAdmin(org.apache.logging.log4j.core.LoggerContext arg0, org.apache.logging.log4j.core.config.LoggerConfig arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "loggerContext", "loggerConfig", "org.apache.logging.log4j2:type..."
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, org.apache.logging.log4j.core.LoggerContext.getName, org.apache.logging.log4j.core.jmx.Server.escape, org.apache.logging.log4j.core.config.LoggerConfig.getName и другие...
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.loggerContext, org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.loggerConfig, org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.management.ObjectName getObjectName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.getName
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLevel() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.getLevel, org.apache.logging.log4j.Level.name
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLevel(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.Level.getLevel, org.apache.logging.log4j.core.config.LoggerConfig.setLevel, org.apache.logging.log4j.core.LoggerContext.updateLoggers
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.loggerConfig, org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAdditive() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.isAdditive
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAdditive(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.setAdditive, org.apache.logging.log4j.core.LoggerContext.updateLoggers
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.loggerConfig, org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.loggerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isIncludeLocation() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.isIncludeLocation
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getFilter() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.getFilter, java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getAppenderRefs() {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.getAppenderRefs, java.util.List.size, java.util.List.get, org.apache.logging.log4j.core.config.AppenderRef.getRef
        // Доступ к полям: org.apache.logging.log4j.core.jmx.LoggerConfigAdmin.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
