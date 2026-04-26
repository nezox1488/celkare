package org.apache.logging.log4j.core.appender.db.jpa;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jpa/AbstractLogEventWrapperEntity.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractLogEventWrapperEntity implements org.apache.logging.log4j.core.LogEvent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private final org.apache.logging.log4j.core.LogEvent wrappedEvent;

    // ========== МЕТОДЫ ==========

    protected AbstractLogEventWrapperEntity() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.AbstractLogEventWrapperEntity$NullLogEvent.<init>, org.apache.logging.log4j.core.appender.db.jpa.AbstractLogEventWrapperEntity.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractLogEventWrapperEntity(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "The wrapped event cannot be nu..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.AbstractLogEventWrapperEntity.wrappedEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LogEvent toImmutable() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.createMemento
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final org.apache.logging.log4j.core.LogEvent getWrappedEvent() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.AbstractLogEventWrapperEntity.wrappedEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLevel(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLoggerName(java.lang.String arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSource(java.lang.StackTraceElement arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMessage(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMarker(org.apache.logging.log4j.Marker arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setThreadId(long arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setThreadName(java.lang.String arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setThreadPriority(int arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setNanoTime(long arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTimeMillis(long arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setThrown(java.lang.Throwable arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContextData(org.apache.logging.log4j.util.ReadOnlyStringMap arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContextMap(java.util.Map arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContextStack(org.apache.logging.log4j.ThreadContext$ContextStack arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLoggerFqcn(java.lang.String arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isIncludeLocation() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.AbstractLogEventWrapperEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.isIncludeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setIncludeLocation(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.AbstractLogEventWrapperEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.setIncludeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isEndOfBatch() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.AbstractLogEventWrapperEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.isEndOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setEndOfBatch(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.AbstractLogEventWrapperEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.setEndOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.util.ReadOnlyStringMap getContextData() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.AbstractLogEventWrapperEntity.getWrappedEvent, org.apache.logging.log4j.core.LogEvent.getContextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
