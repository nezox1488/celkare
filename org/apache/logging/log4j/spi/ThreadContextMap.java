package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/ThreadContextMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ThreadContextMap {

    // ========== МЕТОДЫ ==========

    public abstract void clear();

    public abstract boolean containsKey(java.lang.String arg0);

    public abstract java.lang.String get(java.lang.String arg0);

    public abstract java.util.Map getCopy();

    public abstract java.util.Map getImmutableMapOrNull();

    public abstract boolean isEmpty();

    public abstract void put(java.lang.String arg0, java.lang.String arg1);

    public abstract void remove(java.lang.String arg0);

}
