package org.apache.logging.log4j.core.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/impl/ThreadContextDataInjector$ForDefaultThreadContextMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ThreadContextDataInjector$ForDefaultThreadContextMap implements org.apache.logging.log4j.core.ContextDataInjector {

    // ========== МЕТОДЫ ==========

    public ThreadContextDataInjector$ForDefaultThreadContextMap() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.util.StringMap injectContextData(java.util.List arg0, org.apache.logging.log4j.util.StringMap arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.logging.log4j.ThreadContext.getImmutableContext, java.util.List.isEmpty, java.util.Map.isEmpty, org.apache.logging.log4j.core.impl.ContextDataFactory.emptyFrozenContextData, org.apache.logging.log4j.core.impl.ThreadContextDataInjector$ForDefaultThreadContextMap.frozenStringMap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap frozenStringMap(java.util.Map arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.<init>, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.util.ReadOnlyStringMap rawContextData() {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.ThreadContext.getThreadContextMap, org.apache.logging.log4j.ThreadContext.getImmutableContext, java.util.Map.isEmpty, org.apache.logging.log4j.core.impl.ContextDataFactory.emptyFrozenContextData, org.apache.logging.log4j.core.impl.JdkMapAdapterStringMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
