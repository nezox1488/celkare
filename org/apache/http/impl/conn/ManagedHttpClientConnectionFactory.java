package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/ManagedHttpClientConnectionFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ManagedHttpClientConnectionFactory implements org.apache.http.conn.HttpConnectionFactory {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicLong COUNTER;
    public static final org.apache.http.impl.conn.ManagedHttpClientConnectionFactory INSTANCE;
    private final org.apache.commons.logging.Log log;
    private final org.apache.commons.logging.Log headerlog;
    private final org.apache.commons.logging.Log wirelog;
    private final org.apache.http.io.HttpMessageWriterFactory requestWriterFactory;
    private final org.apache.http.io.HttpMessageParserFactory responseParserFactory;

    // ========== МЕТОДЫ ==========

    public ManagedHttpClientConnectionFactory(org.apache.http.io.HttpMessageWriterFactory arg0, org.apache.http.io.HttpMessageParserFactory arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "org.apache.http.headers", "org.apache.http.wire"
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.impl.conn.ManagedHttpClientConnectionFactory.log, org.apache.http.impl.conn.ManagedHttpClientConnectionFactory.headerlog, org.apache.http.impl.conn.ManagedHttpClientConnectionFactory.wirelog, org.apache.http.impl.io.DefaultHttpRequestWriterFactory.INSTANCE, org.apache.http.impl.conn.ManagedHttpClientConnectionFactory.requestWriterFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ManagedHttpClientConnectionFactory(org.apache.http.io.HttpMessageParserFactory arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.ManagedHttpClientConnectionFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ManagedHttpClientConnectionFactory() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.ManagedHttpClientConnectionFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.ManagedHttpClientConnection create(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.config.ConnectionConfig arg1) {
        // Байткод инструкций: 96
        // Строковые константы: "http-outgoing-"
        // Вызовы методов: org.apache.http.config.ConnectionConfig.getCharset, org.apache.http.config.ConnectionConfig.getMalformedInputAction, org.apache.http.config.ConnectionConfig.getUnmappableInputAction, java.nio.charset.Charset.newDecoder, java.nio.charset.CharsetDecoder.onMalformedInput и другие...
        // Доступ к полям: org.apache.http.config.ConnectionConfig.DEFAULT, java.nio.charset.CodingErrorAction.REPORT, org.apache.http.impl.conn.ManagedHttpClientConnectionFactory.COUNTER, org.apache.http.impl.conn.ManagedHttpClientConnectionFactory.log, org.apache.http.impl.conn.ManagedHttpClientConnectionFactory.headerlog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpConnection create(java.lang.Object arg0, org.apache.http.config.ConnectionConfig arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.ManagedHttpClientConnectionFactory.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
