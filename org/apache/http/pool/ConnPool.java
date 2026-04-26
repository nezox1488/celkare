package org.apache.http.pool;

// Декомпилировано с демаппингом из: org/apache/http/pool/ConnPool.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ConnPool {

    // ========== МЕТОДЫ ==========

    public abstract java.util.concurrent.Future lease(java.lang.Object arg0, java.lang.Object arg1, org.apache.http.concurrent.FutureCallback arg2);

    public abstract void release(java.lang.Object arg0, boolean arg1);

}
