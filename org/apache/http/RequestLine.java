package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/RequestLine.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface RequestLine {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getMethod();

    public abstract org.apache.http.ProtocolVersion getProtocolVersion();

    public abstract java.lang.String getUri();

}
