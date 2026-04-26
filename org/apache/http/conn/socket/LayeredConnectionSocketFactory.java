package org.apache.http.conn.socket;

// Декомпилировано с демаппингом из: org/apache/http/conn/socket/LayeredConnectionSocketFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface LayeredConnectionSocketFactory implements org.apache.http.conn.socket.ConnectionSocketFactory {

    // ========== МЕТОДЫ ==========

    public abstract java.net.Socket createLayeredSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, org.apache.http.protocol.HttpContext arg3) throws java.io.IOException, java.net.UnknownHostException;

}
