package org.apache.logging.log4j.core.appender.db.jpa;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jpa/BasicLogEventEntity.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class BasicLogEventEntity extends org.apache.logging.log4j.core.appender.db.jpa.AbstractLogEventWrapperEntity {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    public BasicLogEventEntity() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.AbstractLogEventWrapperEntity.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicLogEventEntity(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.AbstractLogEventWrapperEntity.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.Level getLevel() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLoggerName() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getLoggerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StackTraceElement getSource() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message getMessage() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.Marker getMarker() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getMarker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getThreadId() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getThreadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getThreadPriority() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getThreadPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getThreadName() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getThreadName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getTimeMillis() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getNanoTime() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getNanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Throwable getThrown() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getThrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.ThrowableProxy getThrownProxy() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getThrownProxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getContextMap() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getContextMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.ThreadContext$ContextStack getContextStack() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getContextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLoggerFqcn() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.BasicLogEventEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getLoggerFqcn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
