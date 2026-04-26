package org.apache.http.pool;

// Декомпилировано с демаппингом из: org/apache/http/pool/ConnPoolControl.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ConnPoolControl {

    // ========== МЕТОДЫ ==========

    public abstract void setMaxTotal(int arg0);

    public abstract int getMaxTotal();

    public abstract void setDefaultMaxPerRoute(int arg0);

    public abstract int getDefaultMaxPerRoute();

    public abstract void setMaxPerRoute(java.lang.Object arg0, int arg1);

    public abstract int getMaxPerRoute(java.lang.Object arg0);

    public abstract org.apache.http.pool.PoolStats getTotalStats();

    public abstract org.apache.http.pool.PoolStats getStats(java.lang.Object arg0);

}
