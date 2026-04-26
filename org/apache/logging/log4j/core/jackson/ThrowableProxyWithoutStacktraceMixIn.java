package org.apache.logging.log4j.core.jackson;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jackson/ThrowableProxyWithoutStacktraceMixIn.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class ThrowableProxyWithoutStacktraceMixIn {

    // ========== ПОЛЯ ==========
    private org.apache.logging.log4j.core.jackson.ThrowableProxyWithoutStacktraceMixIn causeProxy;
    private int commonElementCount;
    private org.apache.logging.log4j.core.impl.ExtendedStackTraceElement[] extendedStackTrace;
    private java.lang.String localizedMessage;
    private java.lang.String message;
    private java.lang.String name;
    private transient java.lang.Throwable throwable;

    // ========== МЕТОДЫ ==========

    ThrowableProxyWithoutStacktraceMixIn() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.String getCauseStackTraceAsString();

    public abstract java.lang.String getExtendedStackTraceAsString();

    public abstract java.lang.StackTraceElement[] getStackTrace();

    public abstract org.apache.logging.log4j.core.impl.ThrowableProxy[] getSuppressedProxies();

    public abstract java.lang.String getSuppressedStackTrace();

    public abstract java.lang.Throwable getThrowable();

}
