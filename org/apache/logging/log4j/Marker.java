package org.apache.logging.log4j;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/Marker.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Marker implements java.io.Serializable {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.Marker addParents(org.apache.logging.log4j.Marker[] arg0);

    public abstract boolean equals(java.lang.Object arg0);

    public abstract java.lang.String getName();

    public abstract org.apache.logging.log4j.Marker[] getParents();

    public abstract int hashCode();

    public abstract boolean hasParents();

    public abstract boolean isInstanceOf(org.apache.logging.log4j.Marker arg0);

    public abstract boolean isInstanceOf(java.lang.String arg0);

    public abstract boolean remove(org.apache.logging.log4j.Marker arg0);

    public abstract org.apache.logging.log4j.Marker setParents(org.apache.logging.log4j.Marker[] arg0);

}
