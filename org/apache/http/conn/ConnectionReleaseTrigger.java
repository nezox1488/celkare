package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/ConnectionReleaseTrigger.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ConnectionReleaseTrigger {

    // ========== МЕТОДЫ ==========

    public abstract void releaseConnection() throws java.io.IOException;

    public abstract void abortConnection() throws java.io.IOException;

}
