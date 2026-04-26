package org.apache.http.conn.scheme;

// Декомпилировано с демаппингом из: org/apache/http/conn/scheme/LayeredSchemeSocketFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface LayeredSchemeSocketFactory implements org.apache.http.conn.scheme.SchemeSocketFactory {

    // ========== МЕТОДЫ ==========

    public abstract java.net.Socket createLayeredSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, boolean arg3) throws java.io.IOException, java.net.UnknownHostException;

}
