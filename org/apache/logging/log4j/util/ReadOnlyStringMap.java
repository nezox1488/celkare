package org.apache.logging.log4j.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/util/ReadOnlyStringMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ReadOnlyStringMap implements java.io.Serializable {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Map toMap();

    public abstract boolean containsKey(java.lang.String arg0);

    public abstract void forEach(org.apache.logging.log4j.util.BiConsumer arg0);

    public abstract void forEach(org.apache.logging.log4j.util.TriConsumer arg0, java.lang.Object arg1);

    public abstract java.lang.Object getValue(java.lang.String arg0);

    public abstract boolean isEmpty();

    public abstract int size();

}
