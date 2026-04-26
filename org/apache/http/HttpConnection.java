package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpConnection implements java.io.Closeable {

    // ========== МЕТОДЫ ==========

    public abstract void close() throws java.io.IOException;

    public abstract boolean isOpen();

    public abstract boolean isStale();

    public abstract void setSocketTimeout(int arg0);

    public abstract int getSocketTimeout();

    public abstract void shutdown() throws java.io.IOException;

    public abstract org.apache.http.HttpConnectionMetrics getMetrics();

}
