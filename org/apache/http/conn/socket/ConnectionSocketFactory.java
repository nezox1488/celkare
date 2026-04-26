package org.apache.http.conn.socket;

// Декомпилировано с демаппингом из: org/apache/http/conn/socket/ConnectionSocketFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ConnectionSocketFactory {

    // ========== МЕТОДЫ ==========

    public abstract java.net.Socket createSocket(org.apache.http.protocol.HttpContext arg0) throws java.io.IOException;

    public abstract java.net.Socket connectSocket(int arg0, java.net.Socket arg1, org.apache.http.HttpHost arg2, java.net.InetSocketAddress arg3, java.net.InetSocketAddress arg4, org.apache.http.protocol.HttpContext arg5) throws java.io.IOException;

}
