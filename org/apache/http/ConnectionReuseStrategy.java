package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/ConnectionReuseStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ConnectionReuseStrategy {

    // ========== МЕТОДЫ ==========

    public abstract boolean keepAlive(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1);

}
