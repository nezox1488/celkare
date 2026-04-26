package org.apache.logging.log4j.core.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/impl/Log4jLogEvent$Builder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Log4jLogEvent$Builder implements org.apache.logging.log4j.core.util.Builder {

    // ========== ПОЛЯ ==========
    private java.lang.String loggerFqcn;
    private org.apache.logging.log4j.Marker marker;
    private org.apache.logging.log4j.Level level;
    private java.lang.String loggerName;
    private org.apache.logging.log4j.message.Message message;
    private java.lang.Throwable thrown;
    private long timeMillis;
    private org.apache.logging.log4j.core.impl.ThrowableProxy thrownProxy;
    private org.apache.logging.log4j.util.StringMap contextData;
    private org.apache.logging.log4j.ThreadContext$ContextStack contextStack;
    private long threadId;
    private java.lang.String threadName;
    private int threadPriority;
    private java.lang.StackTraceElement source;
    private boolean includeLocation;
    private boolean endOfBatch;
    private long nanoTime;

    // ========== МЕТОДЫ ==========

    public Log4jLogEvent$Builder() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.impl.Log4jLogEvent.access$000, org.apache.logging.log4j.core.util.Clock.currentTimeMillis, org.apache.logging.log4j.core.impl.Log4jLogEvent.access$100, org.apache.logging.log4j.ThreadContext.getImmutableStack
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.timeMillis, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.contextData, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.contextStack, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.endOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jLogEvent$Builder(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 166
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.impl.Log4jLogEvent.access$000, org.apache.logging.log4j.core.util.Clock.currentTimeMillis, org.apache.logging.log4j.core.impl.Log4jLogEvent.access$100, org.apache.logging.log4j.ThreadContext.getImmutableStack и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.timeMillis, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.contextData, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.contextStack, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.endOfBatch, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.loggerFqcn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setLevel(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setLoggerFqcn(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.loggerFqcn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setLoggerName(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.loggerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setMarker(org.apache.logging.log4j.Marker arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.marker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setMessage(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setThrown(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setTimeMillis(long arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.timeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setThrownProxy(org.apache.logging.log4j.core.impl.ThrowableProxy arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.thrownProxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setContextMap(java.util.Map arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.logging.log4j.core.impl.ContextDataFactory.createContextData, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.contextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setContextData(org.apache.logging.log4j.util.StringMap arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.contextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setContextStack(org.apache.logging.log4j.ThreadContext$ContextStack arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setThreadId(long arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setThreadName(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.threadName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setThreadPriority(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.threadPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setSource(java.lang.StackTraceElement arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setIncludeLocation(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setEndOfBatch(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.endOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder setNanoTime(long arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent build() {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.<init>, org.apache.logging.log4j.core.impl.Log4jLogEvent.setIncludeLocation, org.apache.logging.log4j.core.impl.Log4jLogEvent.setEndOfBatch
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.loggerName, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.marker, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.loggerFqcn, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.level, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
