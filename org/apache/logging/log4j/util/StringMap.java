package org.apache.logging.log4j.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/util/StringMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface StringMap implements org.apache.logging.log4j.util.ReadOnlyStringMap {

    // ========== МЕТОДЫ ==========

    public abstract void clear();

    public abstract boolean equals(java.lang.Object arg0);

    public abstract void freeze();

    public abstract int hashCode();

    public abstract boolean isFrozen();

    public abstract void putAll(org.apache.logging.log4j.util.ReadOnlyStringMap arg0);

    public abstract void putValue(java.lang.String arg0, java.lang.Object arg1);

    public abstract void remove(java.lang.String arg0);

}
