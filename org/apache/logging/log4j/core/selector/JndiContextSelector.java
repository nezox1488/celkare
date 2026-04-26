package org.apache.logging.log4j.core.selector;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/selector/JndiContextSelector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JndiContextSelector implements org.apache.logging.log4j.core.selector.NamedContextSelector {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.LoggerContext CONTEXT;
    private static final java.util.concurrent.ConcurrentMap CONTEXT_MAP;
    private static final org.apache.logging.log4j.status.StatusLogger LOGGER;

    // ========== МЕТОДЫ ==========

    public JndiContextSelector() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.selector.JndiContextSelector.getContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, boolean arg2, java.net.URI arg3) {
        // Байткод инструкций: 54
        // Строковые константы: "java:comp/env/log4j/context-na...", "Unable to lookup {}", "java:comp/env/log4j/context-na..."
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.core.net.JndiManager.getDefaultManager, org.apache.logging.log4j.core.net.JndiManager.lookup, org.apache.logging.log4j.core.net.JndiManager.close, org.apache.logging.log4j.status.StatusLogger.error и другие...
        // Доступ к полям: org.apache.logging.log4j.core.impl.ContextAnchor.THREAD_CONTEXT, org.apache.logging.log4j.core.selector.JndiContextSelector.LOGGER, org.apache.logging.log4j.core.selector.JndiContextSelector.CONTEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LoggerContext locateContext(java.lang.String arg0, java.lang.Object arg1, java.net.URI arg2) {
        // Байткод инструкций: 30
        // Строковые константы: "A context name is required to ..."
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.error, java.util.concurrent.ConcurrentMap.containsKey, org.apache.logging.log4j.core.LoggerContext.<init>, java.util.concurrent.ConcurrentMap.putIfAbsent, java.util.concurrent.ConcurrentMap.get
        // Доступ к полям: org.apache.logging.log4j.core.selector.JndiContextSelector.LOGGER, org.apache.logging.log4j.core.selector.JndiContextSelector.CONTEXT_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeContext(org.apache.logging.log4j.core.LoggerContext arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.concurrent.ConcurrentMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: org.apache.logging.log4j.core.selector.JndiContextSelector.CONTEXT_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LoggerContext removeContext(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentMap.remove
        // Доступ к полям: org.apache.logging.log4j.core.selector.JndiContextSelector.CONTEXT_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getLoggerContexts() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.concurrent.ConcurrentMap.values, java.util.ArrayList.<init>, java.util.Collections.unmodifiableList
        // Доступ к полям: org.apache.logging.log4j.core.selector.JndiContextSelector.CONTEXT_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
