package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/ConnectionKeepAliveStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ConnectionKeepAliveStrategy {

    // ========== МЕТОДЫ ==========

    public abstract long getKeepAliveDuration(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1);

}
