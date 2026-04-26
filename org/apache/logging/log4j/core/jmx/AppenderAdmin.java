package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/AppenderAdmin.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AppenderAdmin implements org.apache.logging.log4j.core.jmx.AppenderAdminMBean {

    // ========== ПОЛЯ ==========
    private final java.lang.String contextName;
    private final org.apache.logging.log4j.core.Appender appender;
    private final javax.management.ObjectName objectName;

    // ========== МЕТОДЫ ==========

    public AppenderAdmin(java.lang.String arg0, org.apache.logging.log4j.core.Appender arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "contextName", "appender", "org.apache.logging.log4j2:type..."
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, org.apache.logging.log4j.core.jmx.Server.escape, org.apache.logging.log4j.core.Appender.getName, java.lang.String.format и другие...
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AppenderAdmin.contextName, org.apache.logging.log4j.core.jmx.AppenderAdmin.appender, org.apache.logging.log4j.core.jmx.AppenderAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.management.ObjectName getObjectName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AppenderAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.Appender.getName
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AppenderAdmin.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLayout() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.Appender.getLayout, java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AppenderAdmin.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isIgnoreExceptions() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.Appender.ignoreExceptions
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AppenderAdmin.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getErrorHandler() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.Appender.getHandler, java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AppenderAdmin.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFilter() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilterable.getFilter, java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AppenderAdmin.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
