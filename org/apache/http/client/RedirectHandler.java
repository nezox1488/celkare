package org.apache.http.client;

// Декомпилировано с демаппингом из: org/apache/http/client/RedirectHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface RedirectHandler {

    // ========== МЕТОДЫ ==========

    public abstract boolean isRedirectRequested(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1);

    public abstract java.net.URI getLocationURI(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.ProtocolException;

}
