package org.apache.http.conn.scheme;

// Декомпилировано с демаппингом из: org/apache/http/conn/scheme/SchemeSocketFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface SchemeSocketFactory {

    // ========== МЕТОДЫ ==========

    public abstract java.net.Socket createSocket(org.apache.http.params.HttpParams arg0) throws java.io.IOException;

    public abstract java.net.Socket connectSocket(java.net.Socket arg0, java.net.InetSocketAddress arg1, java.net.InetSocketAddress arg2, org.apache.http.params.HttpParams arg3) throws java.io.IOException, java.net.UnknownHostException, org.apache.http.conn.ConnectTimeoutException;

    public abstract boolean isSecure(java.net.Socket arg0) throws java.lang.IllegalArgumentException;

}
