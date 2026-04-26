package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/StatusLine.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface StatusLine {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.ProtocolVersion getProtocolVersion();

    public abstract int getStatusCode();

    public abstract java.lang.String getReasonPhrase();

}
