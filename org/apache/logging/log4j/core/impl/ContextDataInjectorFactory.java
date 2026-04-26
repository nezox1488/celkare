package org.apache.logging.log4j.core.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/impl/ContextDataInjectorFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ContextDataInjectorFactory {

    // ========== МЕТОДЫ ==========

    public ContextDataInjectorFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.ContextDataInjector createInjector() {
        // Байткод инструкций: 33
        // Строковые константы: "log4j2.ContextDataInjector", "Could not create ContextDataIn..."
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, org.apache.logging.log4j.core.impl.ContextDataInjectorFactory.createDefaultInjector, org.apache.logging.log4j.util.LoaderUtil.loadClass, java.lang.Class.asSubclass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.ContextDataInjector createDefaultInjector() {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.ThreadContext.getThreadContextMap, org.apache.logging.log4j.core.impl.ThreadContextDataInjector$ForDefaultThreadContextMap.<init>, org.apache.logging.log4j.core.impl.ThreadContextDataInjector$ForCopyOnWriteThreadContextMap.<init>, org.apache.logging.log4j.core.impl.ThreadContextDataInjector$ForGarbageFreeThreadContextMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
