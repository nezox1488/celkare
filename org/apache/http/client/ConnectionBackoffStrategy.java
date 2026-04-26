package org.apache.http.client;

// Декомпилировано с демаппингом из: org/apache/http/client/ConnectionBackoffStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ConnectionBackoffStrategy {

    // ========== МЕТОДЫ ==========

    public abstract boolean shouldBackoff(java.lang.Throwable arg0);

    public abstract boolean shouldBackoff(org.apache.http.HttpResponse arg0);

}
