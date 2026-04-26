package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpMessage.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpMessage {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.ProtocolVersion getProtocolVersion();

    public abstract boolean containsHeader(java.lang.String arg0);

    public abstract org.apache.http.Header[] getHeaders(java.lang.String arg0);

    public abstract org.apache.http.Header getFirstHeader(java.lang.String arg0);

    public abstract org.apache.http.Header getLastHeader(java.lang.String arg0);

    public abstract org.apache.http.Header[] getAllHeaders();

    public abstract void addHeader(org.apache.http.Header arg0);

    public abstract void addHeader(java.lang.String arg0, java.lang.String arg1);

    public abstract void setHeader(org.apache.http.Header arg0);

    public abstract void setHeader(java.lang.String arg0, java.lang.String arg1);

    public abstract void setHeaders(org.apache.http.Header[] arg0);

    public abstract void removeHeader(org.apache.http.Header arg0);

    public abstract void removeHeaders(java.lang.String arg0);

    public abstract org.apache.http.HeaderIterator headerIterator();

    public abstract org.apache.http.HeaderIterator headerIterator(java.lang.String arg0);

    public abstract org.apache.http.params.HttpParams getParams();

    public abstract void setParams(org.apache.http.params.HttpParams arg0);

}
