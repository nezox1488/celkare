package org.apache.http.impl.conn.tsccm;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/tsccm/PoolEntryRequest.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface PoolEntryRequest {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.impl.conn.tsccm.BasicPoolEntry getPoolEntry(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException, org.apache.http.conn.ConnectionPoolTimeoutException;

    public abstract void abortRequest();

}
