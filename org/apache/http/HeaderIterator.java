package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HeaderIterator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HeaderIterator implements java.util.Iterator {

    // ========== МЕТОДЫ ==========

    public abstract boolean hasNext();

    public abstract org.apache.http.Header nextHeader();

}
