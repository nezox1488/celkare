package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/Header.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface Header {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getName();

    public abstract java.lang.String getValue();

    public abstract org.apache.http.HeaderElement[] getElements() throws org.apache.http.ParseException;

}
