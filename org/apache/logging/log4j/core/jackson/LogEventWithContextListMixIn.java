package org.apache.logging.log4j.core.jackson;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jackson/LogEventWithContextListMixIn.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class LogEventWithContextListMixIn implements org.apache.logging.log4j.core.LogEvent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    LogEventWithContextListMixIn() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.util.Map getContextMap();

    public abstract org.apache.logging.log4j.util.ReadOnlyStringMap getContextData();

    public abstract org.apache.logging.log4j.ThreadContext$ContextStack getContextStack();

    public abstract org.apache.logging.log4j.Level getLevel();

    public abstract java.lang.String getLoggerFqcn();

    public abstract java.lang.String getLoggerName();

    public abstract org.apache.logging.log4j.Marker getMarker();

    public abstract org.apache.logging.log4j.message.Message getMessage();

    public abstract java.lang.StackTraceElement getSource();

    public abstract long getThreadId();

    public abstract java.lang.String getThreadName();

    public abstract int getThreadPriority();

    public abstract java.lang.Throwable getThrown();

    public abstract org.apache.logging.log4j.core.impl.ThrowableProxy getThrownProxy();

    public abstract long getTimeMillis();

    public abstract boolean isEndOfBatch();

    public abstract boolean isIncludeLocation();

    public abstract void setEndOfBatch(boolean arg0);

    public abstract void setIncludeLocation(boolean arg0);

}
