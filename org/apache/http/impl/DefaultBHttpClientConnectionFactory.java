package org.apache.http.impl;

// Декомпилировано с демаппингом из: org/apache/http/impl/DefaultBHttpClientConnectionFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultBHttpClientConnectionFactory implements org.apache.http.HttpConnectionFactory {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.DefaultBHttpClientConnectionFactory INSTANCE;
    private final org.apache.http.config.ConnectionConfig cconfig;
    private final org.apache.http.entity.ContentLengthStrategy incomingContentStrategy;
    private final org.apache.http.entity.ContentLengthStrategy outgoingContentStrategy;
    private final org.apache.http.io.HttpMessageWriterFactory requestWriterFactory;
    private final org.apache.http.io.HttpMessageParserFactory responseParserFactory;

    // ========== МЕТОДЫ ==========

    public DefaultBHttpClientConnectionFactory(org.apache.http.config.ConnectionConfig arg0, org.apache.http.entity.ContentLengthStrategy arg1, org.apache.http.entity.ContentLengthStrategy arg2, org.apache.http.io.HttpMessageWriterFactory arg3, org.apache.http.io.HttpMessageParserFactory arg4) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.config.ConnectionConfig.DEFAULT, org.apache.http.impl.DefaultBHttpClientConnectionFactory.cconfig, org.apache.http.impl.DefaultBHttpClientConnectionFactory.incomingContentStrategy, org.apache.http.impl.DefaultBHttpClientConnectionFactory.outgoingContentStrategy, org.apache.http.impl.DefaultBHttpClientConnectionFactory.requestWriterFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultBHttpClientConnectionFactory(org.apache.http.config.ConnectionConfig arg0, org.apache.http.io.HttpMessageWriterFactory arg1, org.apache.http.io.HttpMessageParserFactory arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.DefaultBHttpClientConnectionFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultBHttpClientConnectionFactory(org.apache.http.config.ConnectionConfig arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.DefaultBHttpClientConnectionFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultBHttpClientConnectionFactory() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.DefaultBHttpClientConnectionFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.impl.DefaultBHttpClientConnection createConnection(java.net.Socket arg0) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.http.config.ConnectionConfig.getBufferSize, org.apache.http.config.ConnectionConfig.getFragmentSizeHint, org.apache.http.impl.ConnSupport.createDecoder, org.apache.http.impl.ConnSupport.createEncoder, org.apache.http.config.ConnectionConfig.getMessageConstraints
        // Доступ к полям: org.apache.http.impl.DefaultBHttpClientConnectionFactory.cconfig, org.apache.http.impl.DefaultBHttpClientConnectionFactory.incomingContentStrategy, org.apache.http.impl.DefaultBHttpClientConnectionFactory.outgoingContentStrategy, org.apache.http.impl.DefaultBHttpClientConnectionFactory.requestWriterFactory, org.apache.http.impl.DefaultBHttpClientConnectionFactory.responseParserFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpConnection createConnection(java.net.Socket arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.DefaultBHttpClientConnectionFactory.createConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
