package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/EofSensorWatcher.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface EofSensorWatcher {

    // ========== МЕТОДЫ ==========

    public abstract boolean eofDetected(java.io.InputStream arg0) throws java.io.IOException;

    public abstract boolean streamClosed(java.io.InputStream arg0) throws java.io.IOException;

    public abstract boolean streamAbort(java.io.InputStream arg0) throws java.io.IOException;

}
