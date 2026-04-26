package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/ThreadContextMap2.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ThreadContextMap2 implements org.apache.logging.log4j.spi.ThreadContextMap {

    // ========== МЕТОДЫ ==========

    public abstract void putAll(java.util.Map arg0);

    public abstract org.apache.logging.log4j.util.StringMap getReadOnlyContextData();

}
