package org.apache.logging.log4j.core.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/impl/MutableLogEvent.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MutableLogEvent implements org.apache.logging.log4j.core.LogEvent, org.apache.logging.log4j.message.ReusableMessage {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.message.Message EMPTY;
    private int threadPriority;
    private long threadId;
    private long timeMillis;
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
    private java.lang.Throwable thrown;
    private org.apache.logging.log4j.core.impl.ThrowableProxy thrownProxy;
    private org.apache.logging.log4j.util.StringMap contextData;
    private org.apache.logging.log4j.Marker marker;
    private java.lang.String loggerFqcn;
    private java.lang.StackTraceElement source;
    private org.apache.logging.log4j.ThreadContext$ContextStack contextStack;
    transient boolean reserved;

    // ========== МЕТОДЫ ==========

    public MutableLogEvent() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.impl.MutableLogEvent.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.Constants.INITIAL_REUSABLE_MESSAGE_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MutableLogEvent(java.lang.StringBuilder arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.impl.ContextDataFactory.createContextData
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.endOfBatch, org.apache.logging.log4j.core.impl.MutableLogEvent.contextData, org.apache.logging.log4j.core.impl.MutableLogEvent.reserved, org.apache.logging.log4j.core.impl.MutableLogEvent.messageText, org.apache.logging.log4j.core.impl.MutableLogEvent.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.impl.Log4jLogEvent toImmutable() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.impl.MutableLogEvent.createMemento
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void initFrom(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getLoggerFqcn, org.apache.logging.log4j.core.LogEvent.getMarker, org.apache.logging.log4j.core.LogEvent.getLevel, org.apache.logging.log4j.core.LogEvent.getLoggerName, org.apache.logging.log4j.core.LogEvent.getTimeMillis и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.loggerFqcn, org.apache.logging.log4j.core.impl.MutableLogEvent.marker, org.apache.logging.log4j.core.impl.MutableLogEvent.level, org.apache.logging.log4j.core.impl.MutableLogEvent.loggerName, org.apache.logging.log4j.core.impl.MutableLogEvent.timeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 65
        // Вызовы методов: org.apache.logging.log4j.util.StringMap.isFrozen, org.apache.logging.log4j.util.StringMap.clear, org.apache.logging.log4j.core.impl.MutableLogEvent.trimMessageText и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.loggerFqcn, org.apache.logging.log4j.core.impl.MutableLogEvent.marker, org.apache.logging.log4j.core.impl.MutableLogEvent.level, org.apache.logging.log4j.core.impl.MutableLogEvent.loggerName, org.apache.logging.log4j.core.impl.MutableLogEvent.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void trimMessageText() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.setLength, java.lang.StringBuilder.trimToSize
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.messageText, org.apache.logging.log4j.core.util.Constants.MAX_REUSABLE_MESSAGE_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getLoggerFqcn() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.loggerFqcn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLoggerFqcn(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.loggerFqcn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.Marker getMarker() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.marker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMarker(org.apache.logging.log4j.Marker arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.marker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.Level getLevel() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.level, org.apache.logging.log4j.Level.OFF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLevel(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getLoggerName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.loggerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLoggerName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.loggerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.message.Message getMessage() {
        // Байткод инструкций: 16
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.message, org.apache.logging.log4j.core.impl.MutableLogEvent.messageText, org.apache.logging.log4j.core.impl.MutableLogEvent.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMessage(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.logging.log4j.core.impl.MutableLogEvent.getMessageTextForWriting, org.apache.logging.log4j.message.ReusableMessage.formatTo, org.apache.logging.log4j.message.ReusableMessage.swapParameters, org.apache.logging.log4j.message.ReusableMessage.getParameterCount, org.apache.logging.log4j.core.impl.MutableLogEvent.canFormatMessageInBackground
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.parameters, org.apache.logging.log4j.core.impl.MutableLogEvent.parameterCount, org.apache.logging.log4j.core.impl.MutableLogEvent.message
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
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.messageText, org.apache.logging.log4j.core.util.Constants.INITIAL_REUSABLE_MESSAGE_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.messageText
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
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.parameters, org.apache.logging.log4j.core.impl.MutableLogEvent.parameterCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.impl.MutableLogEvent.getThrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.messageText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object[] swapParameters(java.lang.Object[] arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short getParameterCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.parameterCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.message.Message memento() {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Arrays.copyOf, java.lang.StringBuilder.toString, org.apache.logging.log4j.message.ParameterizedMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.message, org.apache.logging.log4j.core.impl.MutableLogEvent.parameters, org.apache.logging.log4j.core.impl.MutableLogEvent.parameterCount, org.apache.logging.log4j.core.impl.MutableLogEvent.messageText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getThrown() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setThrown(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getTimeMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.timeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setTimeMillis(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.timeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.impl.ThrowableProxy getThrownProxy() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.impl.ThrowableProxy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.thrownProxy, org.apache.logging.log4j.core.impl.MutableLogEvent.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StackTraceElement getSource() {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.calcLocation
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.source, org.apache.logging.log4j.core.impl.MutableLogEvent.loggerFqcn, org.apache.logging.log4j.core.impl.MutableLogEvent.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.util.ReadOnlyStringMap getContextData() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.contextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getContextMap() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.StringMap.toMap
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.contextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setContextData(org.apache.logging.log4j.util.StringMap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.contextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.ThreadContext$ContextStack getContextStack() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setContextStack(org.apache.logging.log4j.ThreadContext$ContextStack arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getThreadId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setThreadId(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getThreadName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.threadName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setThreadName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.threadName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getThreadPriority() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.threadPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setThreadPriority(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.threadPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isIncludeLocation() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setIncludeLocation(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEndOfBatch() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.endOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEndOfBatch(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.endOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getNanoTime() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setNanoTime(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object writeReplace() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.includeLocation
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

    public org.apache.logging.log4j.core.impl.Log4jLogEvent createMemento() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent.serialize, org.apache.logging.log4j.core.impl.Log4jLogEvent.deserialize
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.includeLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void initializeBuilder(org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.setContextData, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.setContextStack, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.setEndOfBatch, org.apache.logging.log4j.core.impl.Log4jLogEvent$Builder.setIncludeLocation, org.apache.logging.log4j.core.impl.MutableLogEvent.getLevel и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.contextData, org.apache.logging.log4j.core.impl.MutableLogEvent.contextStack, org.apache.logging.log4j.core.impl.MutableLogEvent.endOfBatch, org.apache.logging.log4j.core.impl.MutableLogEvent.includeLocation, org.apache.logging.log4j.core.impl.MutableLogEvent.loggerFqcn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.logging.log4j.message.Message getNonNullImmutableMessage() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.valueOf, org.apache.logging.log4j.message.SimpleMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.MutableLogEvent.message, org.apache.logging.log4j.core.impl.MutableLogEvent.messageText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LogEvent toImmutable() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.impl.MutableLogEvent.toImmutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
