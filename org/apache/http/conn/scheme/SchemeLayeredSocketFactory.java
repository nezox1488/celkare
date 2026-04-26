package org.apache.http.conn.scheme;

// Декомпилировано с демаппингом из: org/apache/http/conn/scheme/SchemeLayeredSocketFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface SchemeLayeredSocketFactory implements org.apache.http.conn.scheme.SchemeSocketFactory {

    // ========== МЕТОДЫ ==========

    public abstract java.net.Socket createLayeredSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, org.apache.http.params.HttpParams arg3) throws java.io.IOException, java.net.UnknownHostException;

}
