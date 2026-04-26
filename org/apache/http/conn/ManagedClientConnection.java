package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/ManagedClientConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ManagedClientConnection implements org.apache.http.HttpClientConnection, org.apache.http.conn.HttpRoutedConnection, org.apache.http.conn.ManagedHttpClientConnection, org.apache.http.conn.ConnectionReleaseTrigger {

    // ========== МЕТОДЫ ==========

    public abstract boolean isSecure();

    public abstract org.apache.http.conn.routing.HttpRoute getRoute();

    public abstract javax.net.ssl.SSLSession getSSLSession();

    public abstract void open(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.protocol.HttpContext arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException;

    public abstract void tunnelTarget(boolean arg0, org.apache.http.params.HttpParams arg1) throws java.io.IOException;

    public abstract void tunnelProxy(org.apache.http.HttpHost arg0, boolean arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException;

    public abstract void layerProtocol(org.apache.http.protocol.HttpContext arg0, org.apache.http.params.HttpParams arg1) throws java.io.IOException;

    public abstract void markReusable();

    public abstract void unmarkReusable();

    public abstract boolean isMarkedReusable();

    public abstract void setState(java.lang.Object arg0);

    public abstract java.lang.Object getState();

    public abstract void setIdleDuration(long arg0, java.util.concurrent.TimeUnit arg1);

}
