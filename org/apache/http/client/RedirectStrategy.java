package org.apache.http.client;

// Декомпилировано с демаппингом из: org/apache/http/client/RedirectStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface RedirectStrategy {

    // ========== МЕТОДЫ ==========

    public abstract boolean isRedirected(org.apache.http.HttpRequest arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.ProtocolException;

    public abstract org.apache.http.client.methods.HttpUriRequest getRedirect(org.apache.http.HttpRequest arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.ProtocolException;

}
