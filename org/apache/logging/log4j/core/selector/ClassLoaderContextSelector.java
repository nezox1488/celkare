package org.apache.logging.log4j.core.selector;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/selector/ClassLoaderContextSelector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ClassLoaderContextSelector implements org.apache.logging.log4j.core.selector.ContextSelector {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicReference DEFAULT_CONTEXT;
    protected static final org.apache.logging.log4j.status.StatusLogger LOGGER;
    protected static final java.util.concurrent.ConcurrentMap CONTEXT_MAP;

    // ========== МЕТОДЫ ==========

    public ClassLoaderContextSelector() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.getContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, boolean arg2, java.net.URI arg3) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.getDefault, org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.locateContext, org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, java.lang.Class.getClassLoader
        // Доступ к полям: org.apache.logging.log4j.core.impl.ContextAnchor.THREAD_CONTEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeContext(org.apache.logging.log4j.core.LoggerContext arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.concurrent.ConcurrentMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.CONTEXT_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLoggerContexts() {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.ArrayList.<init>, java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.CONTEXT_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.LoggerContext locateContext(java.lang.ClassLoader arg0, java.net.URI arg1) {
        // Байткод инструкций: 145
        // Строковые константы: "Setting configuration to {}", "locateContext called with URI ..."
        // Вызовы методов: java.lang.ClassLoader.getSystemClassLoader, org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.toContextMapKey, java.util.concurrent.ConcurrentMap.get, java.lang.ClassLoader.getParent, java.util.concurrent.atomic.AtomicReference.get и другие...
        // Доступ к полям: org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.CONTEXT_MAP, org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.core.LoggerContext createContext(java.lang.String arg0, java.net.URI arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String toContextMapKey(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.System.identityHashCode, java.lang.Integer.toHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.core.LoggerContext getDefault() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get, org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.defaultContextName, org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.createContext, java.util.concurrent.atomic.AtomicReference.compareAndSet
        // Доступ к полям: org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.DEFAULT_CONTEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String defaultContextName() {
        // Байткод инструкций: 2
        // Строковые константы: "Default"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
