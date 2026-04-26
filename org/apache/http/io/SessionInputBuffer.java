package org.apache.http.io;

// Декомпилировано с демаппингом из: org/apache/http/io/SessionInputBuffer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface SessionInputBuffer {

    // ========== МЕТОДЫ ==========

    public abstract int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException;

    public abstract int read(byte[] arg0) throws java.io.IOException;

    public abstract int read() throws java.io.IOException;

    public abstract int readLine(org.apache.http.util.CharArrayBuffer arg0) throws java.io.IOException;

    public abstract java.lang.String readLine() throws java.io.IOException;

    public abstract boolean isDataAvailable(int arg0) throws java.io.IOException;

    public abstract org.apache.http.io.HttpTransportMetrics getMetrics();

}
