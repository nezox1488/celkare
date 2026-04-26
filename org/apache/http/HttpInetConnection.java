package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpInetConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpInetConnection implements org.apache.http.HttpConnection {

    // ========== МЕТОДЫ ==========

    public abstract java.net.InetAddress getLocalAddress();

    public abstract int getLocalPort();

    public abstract java.net.InetAddress getRemoteAddress();

    public abstract int getRemotePort();

}
