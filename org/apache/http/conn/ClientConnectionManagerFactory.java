package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/ClientConnectionManagerFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ClientConnectionManagerFactory {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.conn.ClientConnectionManager newInstance(org.apache.http.params.HttpParams arg0, org.apache.http.conn.scheme.SchemeRegistry arg1);

}
