package org.apache.logging.log4j.core.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/impl/ThrowableProxy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ThrowableProxy implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final java.lang.String TAB = "	";
    private static final java.lang.String CAUSED_BY_LABEL = "Caused by: ";
    private static final java.lang.String SUPPRESSED_LABEL = "Suppressed: ";
    private static final java.lang.String WRAPPED_BY_LABEL = "Wrapped by: ";
    private static final org.apache.logging.log4j.core.impl.ThrowableProxy[] EMPTY_THROWABLE_PROXY_ARRAY;
    private static final char EOL = 10;
    private static final java.lang.String EOL_STR;
    private static final long serialVersionUID = -2752771578252251910;
    private final org.apache.logging.log4j.core.impl.ThrowableProxy causeProxy;
    private int commonElementCount;
    private final org.apache.logging.log4j.core.impl.ExtendedStackTraceElement[] extendedStackTrace;
    private final java.lang.String localizedMessage;
    private final java.lang.String message;
    private final java.lang.String name;
    private final org.apache.logging.log4j.core.impl.ThrowableProxy[] suppressedProxies;
    private final transient java.lang.Throwable throwable;

    // ========== МЕТОДЫ ==========

    private ThrowableProxy() {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.throwable, org.apache.logging.log4j.core.impl.ThrowableProxy.name, org.apache.logging.log4j.core.impl.ThrowableProxy.extendedStackTrace, org.apache.logging.log4j.core.impl.ThrowableProxy.causeProxy, org.apache.logging.log4j.core.impl.ThrowableProxy.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ThrowableProxy(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.impl.ThrowableProxy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ThrowableProxy(java.lang.Throwable arg0, java.util.Set arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.Throwable.getMessage, java.lang.Throwable.getLocalizedMessage и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.throwable, org.apache.logging.log4j.core.impl.ThrowableProxy.name, org.apache.logging.log4j.core.impl.ThrowableProxy.message, org.apache.logging.log4j.core.impl.ThrowableProxy.localizedMessage, org.apache.logging.log4j.core.impl.ThrowableProxy.extendedStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ThrowableProxy(java.lang.Throwable arg0, java.util.Stack arg1, java.util.Map arg2, java.lang.Throwable arg3, java.util.Set arg4, java.util.Set arg5) {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.Object.<init>, java.util.Set.add, java.lang.Object.getClass, java.lang.Class.getName, java.lang.Throwable.getMessage и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.throwable, org.apache.logging.log4j.core.impl.ThrowableProxy.name, org.apache.logging.log4j.core.impl.ThrowableProxy.message, org.apache.logging.log4j.core.impl.ThrowableProxy.localizedMessage, org.apache.logging.log4j.core.impl.ThrowableProxy.extendedStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 86
        // Вызовы методов: java.lang.Object.getClass, org.apache.logging.log4j.core.impl.ThrowableProxy.equals, java.lang.String.equals, java.util.Arrays.equals и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.causeProxy, org.apache.logging.log4j.core.impl.ThrowableProxy.commonElementCount, org.apache.logging.log4j.core.impl.ThrowableProxy.name, org.apache.logging.log4j.core.impl.ThrowableProxy.extendedStackTrace, org.apache.logging.log4j.core.impl.ThrowableProxy.suppressedProxies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void formatCause(java.lang.StringBuilder arg0, java.lang.String arg1, org.apache.logging.log4j.core.impl.ThrowableProxy arg2, java.util.List arg3, org.apache.logging.log4j.core.pattern.TextRenderer arg4) {
        // Байткод инструкций: 9
        // Строковые константы: "Caused by: "
        // Вызовы методов: org.apache.logging.log4j.core.impl.ThrowableProxy.formatThrowableProxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void formatThrowableProxy(java.lang.StringBuilder arg0, java.lang.String arg1, java.lang.String arg2, org.apache.logging.log4j.core.impl.ThrowableProxy arg3, java.util.List arg4, org.apache.logging.log4j.core.pattern.TextRenderer arg5) {
        // Байткод инструкций: 59
        // Строковые константы: "Prefix", "CauseLabel", "Text" и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.pattern.TextRenderer.render, org.apache.logging.log4j.core.impl.ThrowableProxy.renderOn, org.apache.logging.log4j.core.impl.ThrowableProxy.getStackTrace, org.apache.logging.log4j.core.impl.ThrowableProxy.formatElements, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.EOL_STR, org.apache.logging.log4j.core.impl.ThrowableProxy.commonElementCount, org.apache.logging.log4j.core.impl.ThrowableProxy.extendedStackTrace, org.apache.logging.log4j.core.impl.ThrowableProxy.suppressedProxies, org.apache.logging.log4j.core.impl.ThrowableProxy.causeProxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void renderOn(java.lang.StringBuilder arg0, org.apache.logging.log4j.core.pattern.TextRenderer arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Name", ": ", "NameMessageSeparator" и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.pattern.TextRenderer.render
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.message, org.apache.logging.log4j.core.impl.ThrowableProxy.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void formatSuppressed(java.lang.StringBuilder arg0, java.lang.String arg1, org.apache.logging.log4j.core.impl.ThrowableProxy[] arg2, java.util.List arg3, org.apache.logging.log4j.core.pattern.TextRenderer arg4) {
        // Байткод инструкций: 31
        // Строковые константы: "Suppressed: "
        // Вызовы методов: org.apache.logging.log4j.core.impl.ThrowableProxy.formatThrowableProxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void formatElements(java.lang.StringBuilder arg0, java.lang.String arg1, int arg2, java.lang.StackTraceElement[] arg3, org.apache.logging.log4j.core.impl.ExtendedStackTraceElement[] arg4, java.util.List arg5, org.apache.logging.log4j.core.pattern.TextRenderer arg6) {
        // Байткод инструкций: 113
        // Строковые константы: "Prefix", "	... ", "More" и еще 4
        // Вызовы методов: java.util.List.isEmpty, org.apache.logging.log4j.core.impl.ThrowableProxy.formatEntry, org.apache.logging.log4j.core.impl.ThrowableProxy.ignoreElement, org.apache.logging.log4j.core.impl.ThrowableProxy.appendSuppressedCount, org.apache.logging.log4j.core.pattern.TextRenderer.render и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.EOL_STR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void appendSuppressedCount(java.lang.StringBuilder arg0, java.lang.String arg1, int arg2, org.apache.logging.log4j.core.pattern.TextRenderer arg3) {
        // Байткод инструкций: 38
        // Строковые константы: "Prefix", "	... ", "Suppressed" и еще 6
        // Вызовы методов: org.apache.logging.log4j.core.pattern.TextRenderer.render, java.lang.Integer.toString
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.EOL_STR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void formatEntry(org.apache.logging.log4j.core.impl.ExtendedStackTraceElement arg0, java.lang.StringBuilder arg1, java.lang.String arg2, org.apache.logging.log4j.core.pattern.TextRenderer arg3) {
        // Байткод инструкций: 20
        // Строковые константы: "Prefix", "	at ", "At" и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.pattern.TextRenderer.render, org.apache.logging.log4j.core.impl.ExtendedStackTraceElement.renderOn
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.EOL_STR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void formatWrapper(java.lang.StringBuilder arg0, org.apache.logging.log4j.core.impl.ThrowableProxy arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PlainTextRenderer.getInstance, org.apache.logging.log4j.core.impl.ThrowableProxy.formatWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void formatWrapper(java.lang.StringBuilder arg0, org.apache.logging.log4j.core.impl.ThrowableProxy arg1, java.util.List arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PlainTextRenderer.getInstance, org.apache.logging.log4j.core.impl.ThrowableProxy.formatWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void formatWrapper(java.lang.StringBuilder arg0, org.apache.logging.log4j.core.impl.ThrowableProxy arg1, java.util.List arg2, org.apache.logging.log4j.core.pattern.TextRenderer arg3) {
        // Байткод инструкций: 48
        // Строковые константы: "Wrapped by: ", "Text", ""
        // Вызовы методов: org.apache.logging.log4j.core.impl.ThrowableProxy.getCauseProxy, org.apache.logging.log4j.core.impl.ThrowableProxy.getThrowable, org.apache.logging.log4j.core.impl.ThrowableProxy.formatWrapper, java.lang.StringBuilder.append, org.apache.logging.log4j.core.impl.ThrowableProxy.renderOn
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.causeProxy, org.apache.logging.log4j.core.impl.ThrowableProxy.EOL_STR, org.apache.logging.log4j.core.impl.ThrowableProxy.commonElementCount, org.apache.logging.log4j.core.impl.ThrowableProxy.extendedStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.impl.ThrowableProxy getCauseProxy() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.causeProxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCauseStackTraceAsString() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PlainTextRenderer.getInstance, org.apache.logging.log4j.core.impl.ThrowableProxy.getCauseStackTraceAsString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCauseStackTraceAsString(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PlainTextRenderer.getInstance, org.apache.logging.log4j.core.impl.ThrowableProxy.getCauseStackTraceAsString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCauseStackTraceAsString(java.util.List arg0, org.apache.logging.log4j.core.pattern.TextRenderer arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "Wrapped by: ", "Text", ""
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.impl.ThrowableProxy.formatWrapper, java.lang.StringBuilder.append, org.apache.logging.log4j.core.impl.ThrowableProxy.renderOn, org.apache.logging.log4j.core.pattern.TextRenderer.render
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.causeProxy, org.apache.logging.log4j.core.impl.ThrowableProxy.EOL_STR, org.apache.logging.log4j.core.impl.ThrowableProxy.throwable, org.apache.logging.log4j.core.impl.ThrowableProxy.extendedStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCommonElementCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.commonElementCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.core.impl.ExtendedStackTraceElement[] getExtendedStackTrace() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.extendedStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getExtendedStackTraceAsString() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PlainTextRenderer.getInstance, org.apache.logging.log4j.core.impl.ThrowableProxy.getExtendedStackTraceAsString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getExtendedStackTraceAsString(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PlainTextRenderer.getInstance, org.apache.logging.log4j.core.impl.ThrowableProxy.getExtendedStackTraceAsString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getExtendedStackTraceAsString(java.util.List arg0, org.apache.logging.log4j.core.pattern.TextRenderer arg1) {
        // Байткод инструкций: 67
        // Строковые константы: "Name", ": ", "NameMessageSeparator" и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.pattern.TextRenderer.render, java.lang.Throwable.getStackTrace, org.apache.logging.log4j.core.impl.ThrowableProxy.formatElements, org.apache.logging.log4j.core.impl.ThrowableProxy.formatSuppressed и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.name, org.apache.logging.log4j.core.impl.ThrowableProxy.message, org.apache.logging.log4j.core.impl.ThrowableProxy.EOL_STR, org.apache.logging.log4j.core.impl.ThrowableProxy.throwable, org.apache.logging.log4j.core.impl.ThrowableProxy.extendedStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocalizedMessage() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.localizedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getMessage() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StackTraceElement[] getStackTrace() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Throwable.getStackTrace
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.impl.ThrowableProxy[] getSuppressedProxies() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.suppressedProxies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSuppressedStackTrace() {
        // Байткод инструкций: 45
        // Строковые константы: "", "Suppressed Stack Trace Element..."
        // Вызовы методов: org.apache.logging.log4j.core.impl.ThrowableProxy.getSuppressedProxies, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.impl.ThrowableProxy.getExtendedStackTraceAsString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.throwable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 73
        // Вызовы методов: org.apache.logging.log4j.core.impl.ThrowableProxy.hashCode, java.util.Arrays.hashCode, java.lang.String.hashCode и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.causeProxy, org.apache.logging.log4j.core.impl.ThrowableProxy.commonElementCount, org.apache.logging.log4j.core.impl.ThrowableProxy.extendedStackTrace, org.apache.logging.log4j.core.impl.ThrowableProxy.suppressedProxies, org.apache.logging.log4j.core.impl.ThrowableProxy.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean ignoreElement(java.lang.StackTraceElement arg0, java.util.List arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.StackTraceElement.getClassName, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.Class loadClass(java.lang.ClassLoader arg0, java.lang.String arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.ClassLoader.loadClass, org.apache.logging.log4j.util.LoaderUtil.loadClass, org.apache.logging.log4j.core.impl.ThrowableProxy.loadClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Class loadClass(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getClassLoader, org.apache.logging.log4j.core.util.Loader.loadClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.impl.ThrowableProxy$CacheEntry toCacheEntry(java.lang.StackTraceElement arg0, java.lang.Class arg1, boolean arg2) {
        // Байткод инструкций: 92
        // Строковые константы: "?", "?", "/" и еще 1
        // Вызовы методов: java.lang.Class.getProtectionDomain, java.security.ProtectionDomain.getCodeSource, java.security.CodeSource.getLocation, java.net.URL.toString, java.lang.String.replace и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.logging.log4j.core.impl.ExtendedStackTraceElement[] toExtendedStackTrace(java.util.Stack arg0, java.util.Map arg1, java.lang.StackTraceElement[] arg2, java.lang.StackTraceElement[] arg3) {
        // Байткод инструкций: 174
        // Вызовы методов: java.lang.StackTraceElement.equals, java.util.Stack.isEmpty, java.util.Stack.peek, java.lang.StackTraceElement.getClassName, java.lang.Class.getName и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.commonElementCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: ": "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.message, org.apache.logging.log4j.core.impl.ThrowableProxy.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.impl.ThrowableProxy[] toSuppressedProxies(java.lang.Throwable arg0, java.util.Set arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.Throwable.getSuppressed, java.util.ArrayList.<init>, java.util.List.size, java.util.HashSet.<init>, java.util.Set.contains и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.ThrowableProxy.EMPTY_THROWABLE_PROXY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
