package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpResponse.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpResponse implements org.apache.http.HttpMessage {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.StatusLine getStatusLine();

    public abstract void setStatusLine(org.apache.http.StatusLine arg0);

    public abstract void setStatusLine(org.apache.http.ProtocolVersion arg0, int arg1);

    public abstract void setStatusLine(org.apache.http.ProtocolVersion arg0, int arg1, java.lang.String arg2);

    public abstract void setStatusCode(int arg0) throws java.lang.IllegalStateException;

    public abstract void setReasonPhrase(java.lang.String arg0) throws java.lang.IllegalStateException;

    public abstract org.apache.http.HttpEntity getEntity();

    public abstract void setEntity(org.apache.http.HttpEntity arg0);

    public abstract java.util.Locale getLocale();

    public abstract void setLocale(java.util.Locale arg0);

}
