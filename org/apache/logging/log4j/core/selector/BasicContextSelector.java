package org.apache.logging.log4j.core.selector;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/selector/BasicContextSelector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class BasicContextSelector implements org.apache.logging.log4j.core.selector.ContextSelector {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.LoggerContext CONTEXT;

    // ========== МЕТОДЫ ==========

    public BasicContextSelector() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.ThreadLocal.get
        // Доступ к полям: org.apache.logging.log4j.core.impl.ContextAnchor.THREAD_CONTEXT, org.apache.logging.log4j.core.selector.BasicContextSelector.CONTEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, boolean arg2, java.net.URI arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.ThreadLocal.get
        // Доступ к полям: org.apache.logging.log4j.core.impl.ContextAnchor.THREAD_CONTEXT, org.apache.logging.log4j.core.selector.BasicContextSelector.CONTEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LoggerContext locateContext(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.selector.BasicContextSelector.CONTEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeContext(org.apache.logging.log4j.core.LoggerContext arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLoggerContexts() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add, java.util.Collections.unmodifiableList
        // Доступ к полям: org.apache.logging.log4j.core.selector.BasicContextSelector.CONTEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
