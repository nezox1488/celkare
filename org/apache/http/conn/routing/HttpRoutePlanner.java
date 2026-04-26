package org.apache.http.conn.routing;

// Декомпилировано с демаппингом из: org/apache/http/conn/routing/HttpRoutePlanner.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpRoutePlanner {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.conn.routing.HttpRoute determineRoute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException;

}
