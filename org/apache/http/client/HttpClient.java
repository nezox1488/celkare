package org.apache.http.client;

// Декомпилировано с демаппингом из: org/apache/http/client/HttpClient.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpClient {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.params.HttpParams getParams();

    public abstract org.apache.http.conn.ClientConnectionManager getConnectionManager();

    public abstract org.apache.http.HttpResponse execute(org.apache.http.client.methods.HttpUriRequest arg0) throws java.io.IOException, org.apache.http.client.ClientProtocolException;

    public abstract org.apache.http.HttpResponse execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.protocol.HttpContext arg1) throws java.io.IOException, org.apache.http.client.ClientProtocolException;

    public abstract org.apache.http.HttpResponse execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1) throws java.io.IOException, org.apache.http.client.ClientProtocolException;

    public abstract org.apache.http.HttpResponse execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException;

    public abstract java.lang.Object execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.client.ResponseHandler arg1) throws java.io.IOException, org.apache.http.client.ClientProtocolException;

    public abstract java.lang.Object execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.client.ResponseHandler arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException;

    public abstract java.lang.Object execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.client.ResponseHandler arg2) throws java.io.IOException, org.apache.http.client.ClientProtocolException;

    public abstract java.lang.Object execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.client.ResponseHandler arg2, org.apache.http.protocol.HttpContext arg3) throws java.io.IOException, org.apache.http.client.ClientProtocolException;

}
