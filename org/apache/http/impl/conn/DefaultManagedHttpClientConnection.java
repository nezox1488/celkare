package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/DefaultManagedHttpClientConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultManagedHttpClientConnection extends org.apache.http.impl.DefaultBHttpClientConnection implements org.apache.http.conn.ManagedHttpClientConnection, org.apache.http.protocol.HttpContext {

    // ========== ПОЛЯ ==========
    private final java.lang.String field4;
    private final java.util.Map attributes;
    private volatile boolean shutdown;

    // ========== МЕТОДЫ ==========

    public DefaultManagedHttpClientConnection(java.lang.String arg0, int arg1, int arg2, java.nio.charset.CharsetDecoder arg3, java.nio.charset.CharsetEncoder arg4, org.apache.http.config.MessageConstraints arg5, org.apache.http.entity.ContentLengthStrategy arg6, org.apache.http.entity.ContentLengthStrategy arg7, org.apache.http.io.HttpMessageWriterFactory arg8, org.apache.http.io.HttpMessageParserFactory arg9) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.http.impl.DefaultBHttpClientConnection.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.http.impl.conn.DefaultManagedHttpClientConnection.id, org.apache.http.impl.conn.DefaultManagedHttpClientConnection.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultManagedHttpClientConnection(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.conn.DefaultManagedHttpClientConnection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.DefaultManagedHttpClientConnection.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void shutdown() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.DefaultBHttpClientConnection.shutdown
        // Доступ к полям: org.apache.http.impl.conn.DefaultManagedHttpClientConnection.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAttribute(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.http.impl.conn.DefaultManagedHttpClientConnection.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeAttribute(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: org.apache.http.impl.conn.DefaultManagedHttpClientConnection.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAttribute(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: org.apache.http.impl.conn.DefaultManagedHttpClientConnection.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(java.net.Socket arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "Connection already shutdown"
        // Вызовы методов: java.net.Socket.close, java.io.InterruptedIOException.<init>, org.apache.http.impl.DefaultBHttpClientConnection.bind
        // Доступ к полям: org.apache.http.impl.conn.DefaultManagedHttpClientConnection.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.Socket getSocket() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.DefaultBHttpClientConnection.getSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLSession getSSLSession() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.DefaultBHttpClientConnection.getSocket, javax.net.ssl.SSLSocket.getSession
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
