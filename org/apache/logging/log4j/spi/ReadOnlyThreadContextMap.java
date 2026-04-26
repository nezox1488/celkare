package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/ReadOnlyThreadContextMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ReadOnlyThreadContextMap {

    // ========== МЕТОДЫ ==========

    public abstract void clear();

    public abstract boolean containsKey(java.lang.String arg0);

    public abstract java.lang.String get(java.lang.String arg0);

    public abstract java.util.Map getCopy();

    public abstract java.util.Map getImmutableMapOrNull();

    public abstract org.apache.logging.log4j.util.StringMap getReadOnlyContextData();

    public abstract boolean isEmpty();

}
