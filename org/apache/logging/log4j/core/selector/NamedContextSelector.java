package org.apache.logging.log4j.core.selector;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/selector/NamedContextSelector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface NamedContextSelector implements org.apache.logging.log4j.core.selector.ContextSelector {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.core.LoggerContext locateContext(java.lang.String arg0, java.lang.Object arg1, java.net.URI arg2);

    public abstract org.apache.logging.log4j.core.LoggerContext removeContext(java.lang.String arg0);

}
