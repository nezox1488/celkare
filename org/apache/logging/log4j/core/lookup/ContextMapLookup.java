package org.apache.logging.log4j.core.lookup;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/lookup/ContextMapLookup.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ContextMapLookup implements org.apache.logging.log4j.core.lookup.StrLookup {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.ContextDataInjector injector;

    // ========== МЕТОДЫ ==========

    public ContextMapLookup() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.impl.ContextDataInjectorFactory.createInjector
        // Доступ к полям: org.apache.logging.log4j.core.lookup.ContextMapLookup.injector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String lookup(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.lookup.ContextMapLookup.currentContextData, org.apache.logging.log4j.util.ReadOnlyStringMap.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.util.ReadOnlyStringMap currentContextData() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.ContextDataInjector.rawContextData
        // Доступ к полям: org.apache.logging.log4j.core.lookup.ContextMapLookup.injector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String lookup(org.apache.logging.log4j.core.LogEvent arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getContextData, org.apache.logging.log4j.util.ReadOnlyStringMap.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
