package org.apache.logging.log4j.core.selector;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/selector/ContextSelector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ContextSelector {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, boolean arg2);

    public abstract org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, boolean arg2, java.net.URI arg3);

    public abstract java.util.List getLoggerContexts();

    public abstract void removeContext(org.apache.logging.log4j.core.LoggerContext arg0);

}
