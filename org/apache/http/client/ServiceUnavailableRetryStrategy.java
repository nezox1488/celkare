package org.apache.http.client;

// Декомпилировано с демаппингом из: org/apache/http/client/ServiceUnavailableRetryStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ServiceUnavailableRetryStrategy {

    // ========== МЕТОДЫ ==========

    public abstract boolean retryRequest(org.apache.http.HttpResponse arg0, int arg1, org.apache.http.protocol.HttpContext arg2);

    public abstract long getRetryInterval();

}
