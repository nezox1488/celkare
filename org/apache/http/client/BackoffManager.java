package org.apache.http.client;

// Декомпилировано с демаппингом из: org/apache/http/client/BackoffManager.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface BackoffManager {

    // ========== МЕТОДЫ ==========

    public abstract void backOff(org.apache.http.conn.routing.HttpRoute arg0);

    public abstract void probe(org.apache.http.conn.routing.HttpRoute arg0);

}
