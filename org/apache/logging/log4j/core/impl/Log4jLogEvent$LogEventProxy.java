package org.apache.logging.log4j.core.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/impl/Log4jLogEvent$LogEventProxy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class Log4jLogEvent$LogEventProxy implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -8634075037355293699;
    private final java.lang.String loggerFQCN;
    private final org.apache.logging.log4j.Marker marker;
    private final org.apache.logging.log4j.Level level;
    private final java.lang.String loggerName;
    private final transient org.apache.logging.log4j.message.Message message;
    private java.rmi.MarshalledObject marshalledMessage;
    private java.lang.String messageString;
    private final long timeMillis;
    private final transient java.lang.Throwable thrown;
    private final org.apache.logging.log4j.core.impl.ThrowableProxy thrownProxy;
    private final org.apache.logging.log4j.util.StringMap contextData;
    private final org.apache.logging.log4j.ThreadContext$ContextStack contextStack;
    private final long threadId;
    private final java.lang.String threadName;
    private final int threadPriority;
    private final java.lang.StackTraceElement source;
    private final boolean isLocationRequired;
    private final boolean isEndOfBatch;
    private final transient long nanoTime;

    // ========== МЕТОДЫ ==========

    public Log4jLogEvent$LogEventProxy(org.apache.logging.log4j.core.impl.Log4jLogEvent arg0, boolean arg1) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.impl.Log4jLogEvent.access$2600, org.apache.logging.log4j.core.impl.Log4jLogEvent.access$2700, org.apache.logging.log4j.core.impl.Log4jLogEvent.access$2800, org.apache.logging.log4j.core.impl.Log4jLogEvent.access$2900 и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.loggerFQCN, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.marker, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.level, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.loggerName, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4jLogEvent$LogEventProxy(org.apache.logging.log4j.core.LogEvent arg0, boolean arg1) {
        // Байткод инструкций: 88
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.LogEvent.getLoggerFqcn, org.apache.logging.log4j.core.LogEvent.getMarker, org.apache.logging.log4j.core.LogEvent.getLevel, org.apache.logging.log4j.core.LogEvent.getLoggerName и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.loggerFQCN, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.marker, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.level, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.loggerName, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static org.apache.logging.log4j.message.Message memento(org.apache.logging.log4j.message.ReusableMessage arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.ReusableMessage.memento
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.util.StringMap memento(org.apache.logging.log4j.util.ReadOnlyStringMap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.impl.ContextDataFactory.createContextData, org.apache.logging.log4j.util.StringMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.rmi.MarshalledObject marshall(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.rmi.MarshalledObject.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.message.Message.getFormattedMessage, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.marshall, java.io.ObjectOutputStream.defaultWriteObject
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.message, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.messageString, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.marshalledMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object readResolve() {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.message, org.apache.logging.log4j.core.impl.Log4jLogEvent.<init>, org.apache.logging.log4j.core.impl.Log4jLogEvent.setEndOfBatch, org.apache.logging.log4j.core.impl.Log4jLogEvent.setIncludeLocation
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.loggerName, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.marker, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.loggerFQCN, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.level, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.message.Message message() {
        // Байткод инструкций: 19
        // Вызовы методов: java.rmi.MarshalledObject.get, org.apache.logging.log4j.message.SimpleMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.marshalledMessage, org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.messageString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$900(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.loggerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Marker access$1000(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.marker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$1100(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.loggerFQCN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Level access$1200(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.message.Message access$1300(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Throwable access$1400(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.thrown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.core.impl.ThrowableProxy access$1500(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.thrownProxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.util.StringMap access$1600(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.contextData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.ThreadContext$ContextStack access$1700(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.contextStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$1800(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.lang.String access$1900(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.threadName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$2000(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.threadPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.StackTraceElement access$2100(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$2200(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.timeMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$2300(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static boolean access$2400(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.isEndOfBatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$2500(org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.Log4jLogEvent$LogEventProxy.isLocationRequired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
