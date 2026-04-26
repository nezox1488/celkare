package org.apache.http.concurrent;

// Декомпилировано с демаппингом из: org/apache/http/concurrent/FutureCallback.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface FutureCallback {

    // ========== МЕТОДЫ ==========

    public abstract void completed(java.lang.Object arg0);

    public abstract void failed(java.lang.Exception arg0);

    public abstract void cancelled();

}
