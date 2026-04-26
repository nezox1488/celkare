package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/AsyncAppenderAdmin.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AsyncAppenderAdmin implements org.apache.logging.log4j.core.jmx.AsyncAppenderAdminMBean {

    // ========== ПОЛЯ ==========
    private final java.lang.String contextName;
    private final org.apache.logging.log4j.core.appender.AsyncAppender asyncAppender;
    private final javax.management.ObjectName objectName;

    // ========== МЕТОДЫ ==========

    public AsyncAppenderAdmin(java.lang.String arg0, org.apache.logging.log4j.core.appender.AsyncAppender arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "contextName", "async appender", "org.apache.logging.log4j2:type..."
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, org.apache.logging.log4j.core.jmx.Server.escape, org.apache.logging.log4j.core.appender.AsyncAppender.getName, java.lang.String.format и другие...
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.contextName, org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.asyncAppender, org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.management.ObjectName getObjectName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.objectName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.getName
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.asyncAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLayout() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.getLayout, java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.asyncAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isIgnoreExceptions() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.ignoreExceptions
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.asyncAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getErrorHandler() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.getHandler, java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.asyncAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFilter() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.getFilter, java.lang.String.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.asyncAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getAppenderRefs() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.getAppenderRefStrings
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.asyncAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isIncludeLocation() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.isIncludeLocation
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.asyncAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBlocking() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.isBlocking
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.asyncAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getErrorRef() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.getErrorRef
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.asyncAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getQueueCapacity() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.getQueueCapacity
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.asyncAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getQueueRemainingCapacity() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.AsyncAppender.getQueueRemainingCapacity
        // Доступ к полям: org.apache.logging.log4j.core.jmx.AsyncAppenderAdmin.asyncAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
