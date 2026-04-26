package org.apache.http.client.methods;

// Декомпилировано с демаппингом из: org/apache/http/client/methods/HttpExecutionAware.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpExecutionAware {

    // ========== МЕТОДЫ ==========

    public abstract boolean isAborted();

    public abstract void setCancellable(org.apache.http.concurrent.Cancellable arg0);

}
