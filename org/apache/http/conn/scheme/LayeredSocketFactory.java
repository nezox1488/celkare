package org.apache.http.conn.scheme;

// Декомпилировано с демаппингом из: org/apache/http/conn/scheme/LayeredSocketFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface LayeredSocketFactory implements org.apache.http.conn.scheme.SocketFactory {

    // ========== МЕТОДЫ ==========

    public abstract java.net.Socket createSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, boolean arg3) throws java.io.IOException, java.net.UnknownHostException;

}
