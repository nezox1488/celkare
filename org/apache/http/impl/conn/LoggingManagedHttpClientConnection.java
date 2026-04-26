package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/LoggingManagedHttpClientConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class LoggingManagedHttpClientConnection extends org.apache.http.impl.conn.DefaultManagedHttpClientConnection {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.commons.logging.Log headerlog;
    private final org.apache.http.impl.conn.Wire wire;

    // ========== МЕТОДЫ ==========

    public LoggingManagedHttpClientConnection(java.lang.String arg0, org.apache.commons.logging.Log arg1, org.apache.commons.logging.Log arg2, org.apache.commons.logging.Log arg3, int arg4, int arg5, java.nio.charset.CharsetDecoder arg6, java.nio.charset.CharsetEncoder arg7, org.apache.http.config.MessageConstraints arg8, org.apache.http.entity.ContentLengthStrategy arg9, org.apache.http.entity.ContentLengthStrategy arg10, org.apache.http.io.HttpMessageWriterFactory arg11, org.apache.http.io.HttpMessageParserFactory arg12) {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.http.impl.conn.DefaultManagedHttpClientConnection.<init>, org.apache.http.impl.conn.Wire.<init>
        // Доступ к полям: org.apache.http.impl.conn.LoggingManagedHttpClientConnection.log, org.apache.http.impl.conn.LoggingManagedHttpClientConnection.headerlog, org.apache.http.impl.conn.LoggingManagedHttpClientConnection.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 20
        // Строковые константы: ": Close connection"
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, org.apache.http.impl.conn.LoggingManagedHttpClientConnection.getId, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.conn.LoggingManagedHttpClientConnection.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() throws java.io.IOException {
        // Байткод инструкций: 20
        // Строковые константы: ": Shutdown connection"
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, org.apache.http.impl.conn.LoggingManagedHttpClientConnection.getId, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.conn.LoggingManagedHttpClientConnection.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.io.InputStream getSocketInputStream(java.net.Socket arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.impl.conn.DefaultManagedHttpClientConnection.getSocketInputStream, org.apache.http.impl.conn.Wire.enabled, org.apache.http.impl.conn.LoggingInputStream.<init>
        // Доступ к полям: org.apache.http.impl.conn.LoggingManagedHttpClientConnection.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.io.OutputStream getSocketOutputStream(java.net.Socket arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.impl.conn.DefaultManagedHttpClientConnection.getSocketOutputStream, org.apache.http.impl.conn.Wire.enabled, org.apache.http.impl.conn.LoggingOutputStream.<init>
        // Доступ к полям: org.apache.http.impl.conn.LoggingManagedHttpClientConnection.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void onResponseReceived(org.apache.http.HttpResponse arg0) {
        // Байткод инструкций: 59
        // Строковые константы: " << ", " << "
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, org.apache.http.impl.conn.LoggingManagedHttpClientConnection.getId, java.lang.StringBuilder.append, org.apache.http.HttpResponse.getStatusLine и другие...
        // Доступ к полям: org.apache.http.impl.conn.LoggingManagedHttpClientConnection.headerlog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onRequestSubmitted(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 59
        // Строковые константы: " >> ", " >> "
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, org.apache.http.impl.conn.LoggingManagedHttpClientConnection.getId, java.lang.StringBuilder.append, org.apache.http.HttpRequest.getRequestLine и другие...
        // Доступ к полям: org.apache.http.impl.conn.LoggingManagedHttpClientConnection.headerlog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
