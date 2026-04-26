package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/RingBufferLogEvent.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RingBufferLogEvent implements org.apache.logging.log4j.core.LogEvent, org.apache.logging.log4j.message.ReusableMessage, java.lang.CharSequence {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.core.async.RingBufferLogEvent$Factory FACTORY;
    private static final long serialVersionUID = 8462119088943934758;
    private static final org.apache.logging.log4j.message.Message EMPTY;
    private int threadPriority;
    private long threadId;
    private long currentTimeMillis;
    private long nanoTime;
    private short parameterCount;
    private boolean includeLocation;
    private boolean endOfBatch;
    private org.apache.logging.log4j.Level level;
    private java.lang.String threadName;
    private java.lang.String loggerName;
    private org.apache.logging.log4j.message.Message message;
    private java.lang.StringBuilder messageText;
    private java.lang.Object[] parameters;
    private transient java.lang.Throwable thrown;
    private org.apache.logging.log4j.core.impl.ThrowableProxy thrownProxy;
    private org.apache.logging.log4j.util.StringMap contextData;
    private org.apache.logging.log4j.Marker marker;
    private java.lang.String fqcn;
    private java.lang.StackTraceElement location;
    private org.apache.logging.log4j.ThreadContext$ContextStack contextStack;
    private transient org.apache.logging.log4j.core.async.AsyncLogger asyncLogger;

    // ========== МЕТОДЫ ==========

    public RingBufferLogEvent() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.impl.ContextDataFactory.createContextData
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.endOfBatch, org.apache.logging.log4j.core.async.RingBufferLogEvent.contextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setValues(org.apache.logging.log4j.core.async.AsyncLogger arg0, java.lang.String arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, org.apache.logging.log4j.Level arg4, org.apache.logging.log4j.message.Message arg5, java.lang.Throwable arg6, org.apache.logging.log4j.util.StringMap arg7, org.apache.logging.log4j.ThreadContext$ContextStack arg8, long arg9, java.lang.String arg10, int arg11, java.lang.StackTraceElement arg12, long arg13, long arg14) {
        // Байткод инструкций: 49
        // Вызовы методов: org.apache.logging.log4j.core.async.RingBufferLogEvent.setMessage
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.threadPriority, org.apache.logging.log4j.core.async.RingBufferLogEvent.threadId, org.apache.logging.log4j.core.async.RingBufferLogEvent.currentTimeMillis, org.apache.logging.log4j.core.async.RingBufferLogEvent.nanoTime, org.apache.logging.log4j.core.async.RingBufferLogEvent.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LogEvent toImmutable() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.async.RingBufferLogEvent.createMemento
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setMessage(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.logging.log4j.core.async.RingBufferLogEvent.getMessageTextForWriting, org.apache.logging.log4j.message.ReusableMessage.formatTo, org.apache.logging.log4j.message.ReusableMessage.swapParameters, org.apache.logging.log4j.message.ReusableMessage.getParameterCount, org.apache.logging.log4j.core.async.RingBufferLogEvent.canFormatMessageInBackground
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.parameters, org.apache.logging.log4j.core.async.RingBufferLogEvent.parameterCount, org.apache.logging.log4j.core.async.RingBufferLogEvent.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean canFormatMessageInBackground(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.isAnnotationPresent
        // Доступ к полям: org.apache.logging.log4j.core.util.Constants.FORMAT_MESSAGES_IN_BACKGROUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.StringBuilder getMessageTextForWriting() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.setLength
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.messageText, org.apache.logging.log4j.core.util.Constants.INITIAL_REUSABLE_MESSAGE_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLogger.actualAsyncLog
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.endOfBatch, org.apache.logging.log4j.core.async.RingBufferLogEvent.asyncLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEndOfBatch() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.endOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEndOfBatch(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.endOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isIncludeLocation() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setIncludeLocation(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getLoggerName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.loggerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.Marker getMarker() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.marker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLoggerFqcn() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.fqcn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.Level getLevel() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.level, org.apache.logging.log4j.Level.OFF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message getMessage() {
        // Байткод инструкций: 16
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.message, org.apache.logging.log4j.core.async.RingBufferLogEvent.messageText, org.apache.logging.log4j.core.async.RingBufferLogEvent.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.StringBuilder.toString, org.apache.logging.log4j.message.Message.getFormattedMessage
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.messageText, org.apache.logging.log4j.core.async.RingBufferLogEvent.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] getParameters() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.parameters, org.apache.logging.log4j.core.async.RingBufferLogEvent.parameterCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.async.RingBufferLogEvent.getThrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.messageText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object[] swapParameters(java.lang.Object[] arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short getParameterCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.parameterCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.message.Message memento() {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Arrays.copyOf, java.lang.StringBuilder.toString, org.apache.logging.log4j.message.ParameterizedMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.message, org.apache.logging.log4j.core.async.RingBufferLogEvent.parameters, org.apache.logging.log4j.core.async.RingBufferLogEvent.parameterCount, org.apache.logging.log4j.core.async.RingBufferLogEvent.messageText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int length() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.StringBuilder.length
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.messageText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char charAt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.StringBuilder.charAt
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.messageText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.CharSequence subSequence(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.StringBuilder.subSequence
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.messageText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.message.Message getNonNullImmutableMessage() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.valueOf, org.apache.logging.log4j.message.SimpleMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.message, org.apache.logging.log4j.core.async.RingBufferLogEvent.messageText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getThrown() {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.impl.ThrowableProxy.getThrowable
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.thrown, org.apache.logging.log4j.core.async.RingBufferLogEvent.thrownProxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.ThrowableProxy getThrownProxy() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.impl.ThrowableProxy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.thrownProxy, org.apache.logging.log4j.core.async.RingBufferLogEvent.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.util.ReadOnlyStringMap getContextData() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.contextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setContextData(org.apache.logging.log4j.util.StringMap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.contextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getContextMap() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.StringMap.toMap
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.contextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.ThreadContext$ContextStack getContextStack() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getThreadId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String getThreadName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.threadName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getThreadPriority() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.threadPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.StackTraceElement getSource() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.location
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getTimeMillis() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.message.TimestampMessage.getTimestamp
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.message, org.apache.logging.log4j.core.async.RingBufferLogEvent.currentTimeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getNanoTime() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void clear() {
        // Байткод инструкций: 68
        // Вызовы методов: org.apache.logging.log4j.util.StringMap.isFrozen, org.apache.logging.log4j.util.StringMap.clear, org.apache.logging.log4j.core.async.RingBufferLogEvent.trimMessageText и другие...
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.asyncLogger, org.apache.logging.log4j.core.async.RingBufferLogEvent.loggerName, org.apache.logging.log4j.core.async.RingBufferLogEvent.marker, org.apache.logging.log4j.core.async.RingBufferLogEvent.fqcn, org.apache.logging.log4j.core.async.RingBufferLogEvent.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void trimMessageText() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.setLength, java.lang.StringBuilder.trimToSize
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.messageText, org.apache.logging.log4j.core.util.Constants.MAX_REUSABLE_MESSAGE_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.async.RingBufferLogEvent.getThrownProxy, java.io.ObjectOutputStream.defaultWriteObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LogEvent createMemento() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.<init>, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void initializeBuilder(org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.setContextData, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.setContextStack, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.setEndOfBatch, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.setIncludeLocation, org.apache.logging.log4j.core.async.RingBufferLogEvent.getLevel и другие...
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.contextData, org.apache.logging.log4j.core.async.RingBufferLogEvent.contextStack, org.apache.logging.log4j.core.async.RingBufferLogEvent.endOfBatch, org.apache.logging.log4j.core.async.RingBufferLogEvent.includeLocation, org.apache.logging.log4j.core.async.RingBufferLogEvent.fqcn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.StringBuilder access$102(org.apache.logging.log4j.core.async.RingBufferLogEvent arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.messageText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] access$202(org.apache.logging.log4j.core.async.RingBufferLogEvent arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.async.RingBufferLogEvent.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
