package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/ClientConnectionOperator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ClientConnectionOperator {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.conn.OperatedClientConnection createConnection();

    public abstract void openConnection(org.apache.http.conn.OperatedClientConnection arg0, org.apache.http.HttpHost arg1, java.net.InetAddress arg2, org.apache.http.protocol.HttpContext arg3, org.apache.http.params.HttpParams arg4) throws java.io.IOException;

    public abstract void updateSecureConnection(org.apache.http.conn.OperatedClientConnection arg0, org.apache.http.HttpHost arg1, org.apache.http.protocol.HttpContext arg2, org.apache.http.params.HttpParams arg3) throws java.io.IOException;

}
