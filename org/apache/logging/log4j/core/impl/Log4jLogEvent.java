package org.apache.logging.log4j.core.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/impl/Log4jLogEvent.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Log4jLogEvent implements org.apache.logging.log4j.core.LogEvent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -8393305700508709443;
    private static final org.apache.logging.log4j.core.util.Clock CLOCK;
    private static volatile org.apache.logging.log4j.core.util.NanoClock nanoClock;
    private static final org.apache.logging.log4j.core.ContextDataInjector CONTEXT_DATA_INJECTOR;
    private final java.lang.String loggerFqcn;
    private final org.apache.logging.log4j.Marker marker;
    private final org.apache.logging.log4j.Level level;
    private final java.lang.String loggerName;
    private org.apache.logging.log4j.message.Message message;
    private final long timeMillis;
    private final transient java.lang.Throwable thrown;
    private org.apache.logging.log4j.core.impl.ThrowableProxy thrownProxy;
    private final org.apache.logging.log4j.util.StringMap contextData;
    private final org.apache.logging.log4j.ThreadContext$ContextStack contextStack;
    private long threadId;
    private java.lang.String threadName;
    private int threadPriority;
    private java.lang.StackTraceElement source;
    private boolean includeLocation;
    private boolean endOfBatch;
    private final transient long nanoTime;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder newBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Log4jLogEvent() {
        // Байткод инструкций: 21
        // Строковые константы: "", ""
        // Вызовы методов: org.apache.logging.log4j.core.util.Clock.currentTimeMillis, org.apache.logging.log4j.core.util.NanoClock.nanoTime, org.apache.logging.log4j.core.impl.Log4jLogEvent.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.CLOCK, org.apache.logging.log4j.core.impl.Log4jLogEvent.nanoClock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jLogEvent(long arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "", ""
        // Вызовы методов: org.apache.logging.log4j.core.util.NanoClock.nanoTime, org.apache.logging.log4j.core.impl.Log4jLogEvent.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.nanoClock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jLogEvent(java.lang.String arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, org.apache.logging.log4j.Level arg3, org.apache.logging.log4j.message.Message arg4, java.lang.Throwable arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jLogEvent(java.lang.String arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, org.apache.logging.log4j.Level arg3, org.apache.logging.log4j.message.Message arg4, java.util.List arg5, java.lang.Throwable arg6) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.createContextData, org.apache.logging.log4j.ThreadContext.getDepth, org.apache.logging.log4j.ThreadContext.cloneStack, org.apache.logging.log4j.message.TimestampMessage.getTimestamp, org.apache.logging.log4j.core.util.Clock.currentTimeMillis
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.CLOCK, org.apache.logging.log4j.core.impl.Log4jLogEvent.nanoClock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jLogEvent(java.lang.String arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, org.apache.logging.log4j.Level arg3, org.apache.logging.log4j.message.Message arg4, java.lang.Throwable arg5, java.util.Map arg6, org.apache.logging.log4j.ThreadContext$ContextStack arg7, java.lang.String arg8, java.lang.StackTraceElement arg9, long arg10) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.createContextData, org.apache.logging.log4j.core.util.NanoClock.nanoTime, org.apache.logging.log4j.core.impl.Log4jLogEvent.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.nanoClock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.impl.Log4jLogEvent createEvent(java.lang.String arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, org.apache.logging.log4j.Level arg3, org.apache.logging.log4j.message.Message arg4, java.lang.Throwable arg5, org.apache.logging.log4j.core.impl.ThrowableProxy arg6, java.util.Map arg7, org.apache.logging.log4j.ThreadContext$ContextStack arg8, java.lang.String arg9, java.lang.StackTraceElement arg10, long arg11) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.createContextData, org.apache.logging.log4j.core.util.NanoClock.nanoTime, org.apache.logging.log4j.core.impl.Log4jLogEvent.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.nanoClock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Log4jLogEvent(java.lang.String arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, org.apache.logging.log4j.Level arg3, org.apache.logging.log4j.message.Message arg4, java.lang.Throwable arg5, org.apache.logging.log4j.core.impl.ThrowableProxy arg6, org.apache.logging.log4j.util.StringMap arg7, org.apache.logging.log4j.ThreadContext$ContextStack arg8, long arg9, java.lang.String arg10, int arg11, java.lang.StackTraceElement arg12, long arg13, long arg14) {
        // Байткод инструкций: 88
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.impl.ContextDataFactory.createContextData, org.apache.logging.log4j.message.TimestampMessage.getTimestamp, org.apache.logging.log4j.message.LoggerNameAwareMessage.setLoggerName и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.endOfBatch, org.apache.logging.log4j.core.impl.Log4jLogEvent.loggerName, org.apache.logging.log4j.core.impl.Log4jLogEvent.marker, org.apache.logging.log4j.core.impl.Log4jLogEvent.loggerFqcn, org.apache.logging.log4j.Level.OFF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static org.apache.logging.log4j.util.StringMap createContextData(java.util.Map arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.logging.log4j.core.impl.ContextDataFactory.createContextData, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.util.StringMap createContextData(java.util.List arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.impl.ContextDataFactory.createContextData, org.apache.logging.log4j.core.ContextDataInjector.injectContextData
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.CONTEXT_DATA_INJECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.NanoClock getNanoClock() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.nanoClock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setNanoClock(org.apache.logging.log4j.core.util.NanoClock arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "NanoClock must be non-null", "Using {} for nanosecond timest..."
        // Вызовы методов: java.util.Objects.requireNonNull, org.apache.logging.log4j.status.StatusLogger.getLogger, java.lang.Object.getClass, java.lang.Class.getSimpleName, org.apache.logging.log4j.status.StatusLogger.trace
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.nanoClock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder asBuilder() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent toImmutable() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.getMessage, org.apache.logging.log4j.core.impl.Log4jLogEvent.makeMessageImmutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.Level getLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLoggerName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.loggerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message getMessage() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void makeMessageImmutable() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.message.Message.getFormattedMessage, org.apache.logging.log4j.message.SimpleMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getThreadId() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getId
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String getThreadName() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getName
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.threadName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getThreadPriority() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getPriority
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.threadPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getTimeMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.timeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Throwable getThrown() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.ThrowableProxy getThrownProxy() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.impl.ThrowableProxy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.thrownProxy, org.apache.logging.log4j.core.impl.Log4jLogEvent.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.Marker getMarker() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.marker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLoggerFqcn() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.loggerFqcn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.util.ReadOnlyStringMap getContextData() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.contextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getContextMap() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.StringMap.toMap
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.contextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.ThreadContext$ContextStack getContextStack() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StackTraceElement getSource() {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.calcLocation
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.source, org.apache.logging.log4j.core.impl.Log4jLogEvent.loggerFqcn, org.apache.logging.log4j.core.impl.Log4jLogEvent.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StackTraceElement calcLocation(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Throwable.<init>, java.lang.Throwable.getStackTrace, java.lang.StackTraceElement.getClassName, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isIncludeLocation() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setIncludeLocation(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEndOfBatch() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.endOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEndOfBatch(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.endOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getNanoTime() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected java.lang.Object writeReplace() {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.getThrownProxy, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.Serializable serialize(org.apache.logging.log4j.core.LogEvent arg0, boolean arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getThrownProxy, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.Serializable serialize(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.getThrownProxy, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean canDeserialize(java.io.Serializable arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.core.impl.Log4jLogEvent deserialize(java.io.Serializable arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "Event cannot be null", "Event is not a serialized LogE..."
        // Вызовы методов: java.util.Objects.requireNonNull, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.access$900, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.access$1000, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.access$1100, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.access$1200 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.InvalidObjectException {
        // Байткод инструкций: 5
        // Строковые константы: "Proxy required"
        // Вызовы методов: java.io.InvalidObjectException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LogEvent createMemento() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.createMemento
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.LogEvent createMemento(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.<init>, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.impl.Log4jLogEvent createMemento(org.apache.logging.log4j.core.LogEvent arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.serialize, org.apache.logging.log4j.core.impl.Log4jLogEvent.deserialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 47
        // Строковые константы: "root", "Logger=", " Level=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.isEmpty, java.lang.StringBuilder.append, org.apache.logging.log4j.Level.name, org.apache.logging.log4j.message.Message.getFormattedMessage
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.loggerName, org.apache.logging.log4j.core.impl.Log4jLogEvent.level, org.apache.logging.log4j.core.impl.Log4jLogEvent.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 253
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals, org.apache.logging.log4j.Level.equals, java.lang.StackTraceElement.equals, org.apache.logging.log4j.Marker.equals и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.endOfBatch, org.apache.logging.log4j.core.impl.Log4jLogEvent.includeLocation, org.apache.logging.log4j.core.impl.Log4jLogEvent.timeMillis, org.apache.logging.log4j.core.impl.Log4jLogEvent.nanoTime, org.apache.logging.log4j.core.impl.Log4jLogEvent.loggerFqcn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 226
        // Вызовы методов: java.lang.String.hashCode, org.apache.logging.log4j.Marker.hashCode, org.apache.logging.log4j.Level.hashCode, java.lang.Object.hashCode, org.apache.logging.log4j.core.impl.ThrowableProxy.hashCode и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.loggerFqcn, org.apache.logging.log4j.core.impl.Log4jLogEvent.marker, org.apache.logging.log4j.core.impl.Log4jLogEvent.level, org.apache.logging.log4j.core.impl.Log4jLogEvent.loggerName, org.apache.logging.log4j.core.impl.Log4jLogEvent.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.core.LogEvent toImmutable() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.toImmutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.core.util.Clock access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.CLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.util.StringMap access$100(java.util.List arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.createContextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.util.StringMap access$200(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.contextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.core.impl.ThrowableProxy access$300(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.thrownProxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.StackTraceElement access$400(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$500(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.lang.String access$600(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.threadName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$700(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.threadPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Log4jLogEvent(java.lang.String arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, org.apache.logging.log4j.Level arg3, org.apache.logging.log4j.message.Message arg4, java.lang.Throwable arg5, org.apache.logging.log4j.core.impl.ThrowableProxy arg6, org.apache.logging.log4j.util.StringMap arg7, org.apache.logging.log4j.ThreadContext$ContextStack arg8, long arg9, java.lang.String arg10, int arg11, java.lang.StackTraceElement arg12, long arg13, long arg14, org.apache.logging.log4j.core.impl.Log4jLogEvent$1 arg15) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String access$2600(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.loggerFqcn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Marker access$2700(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.marker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Level access$2800(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$2900(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.loggerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.message.Message access$3000(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$3100(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.timeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.lang.Throwable access$3200(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.ThreadContext$ContextStack access$3300(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$3400(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.endOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static long access$3500(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
