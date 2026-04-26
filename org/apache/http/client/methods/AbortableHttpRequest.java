package org.apache.http.client.methods;

// Декомпилировано с демаппингом из: org/apache/http/client/methods/AbortableHttpRequest.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface AbortableHttpRequest {

    // ========== МЕТОДЫ ==========

    public abstract void setConnectionRequest(org.apache.http.conn.ClientConnectionRequest arg0) throws java.io.IOException;

    public abstract void setReleaseTrigger(org.apache.http.conn.ConnectionReleaseTrigger arg0) throws java.io.IOException;

    public abstract void abort();

}
