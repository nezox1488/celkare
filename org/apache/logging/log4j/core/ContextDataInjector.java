package org.apache.logging.log4j.core;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/ContextDataInjector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ContextDataInjector {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.util.StringMap injectContextData(java.util.List arg0, org.apache.logging.log4j.util.StringMap arg1);

    public abstract org.apache.logging.log4j.util.ReadOnlyStringMap rawContextData();

}
