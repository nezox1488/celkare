package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/ObjectThreadContextMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ObjectThreadContextMap implements org.apache.logging.log4j.spi.CleanableThreadContextMap {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object getValue(java.lang.String arg0);

    public abstract void putValue(java.lang.String arg0, java.lang.Object arg1);

    public abstract void putAllValues(java.util.Map arg0);

}
