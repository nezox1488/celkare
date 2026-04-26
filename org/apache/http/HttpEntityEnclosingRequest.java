package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpEntityEnclosingRequest.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpEntityEnclosingRequest implements org.apache.http.HttpRequest {

    // ========== МЕТОДЫ ==========

    public abstract boolean expectContinue();

    public abstract void setEntity(org.apache.http.HttpEntity arg0);

    public abstract org.apache.http.HttpEntity getEntity();

}
