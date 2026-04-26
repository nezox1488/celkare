package org.apache.http.io;

// Декомпилировано с демаппингом из: org/apache/http/io/SessionOutputBuffer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface SessionOutputBuffer {

    // ========== МЕТОДЫ ==========

    public abstract void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException;

    public abstract void write(byte[] arg0) throws java.io.IOException;

    public abstract void write(int arg0) throws java.io.IOException;

    public abstract void writeLine(java.lang.String arg0) throws java.io.IOException;

    public abstract void writeLine(org.apache.http.util.CharArrayBuffer arg0) throws java.io.IOException;

    public abstract void flush() throws java.io.IOException;

    public abstract org.apache.http.io.HttpTransportMetrics getMetrics();

}
