package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpConnectionMetrics.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpConnectionMetrics {

    // ========== МЕТОДЫ ==========

    public abstract long getRequestCount();

    public abstract long getResponseCount();

    public abstract long getSentBytesCount();

    public abstract long getReceivedBytesCount();

    public abstract java.lang.Object getMetric(java.lang.String arg0);

    public abstract void reset();

}
