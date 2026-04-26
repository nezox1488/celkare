package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/HttpClientConnectionOperator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class HttpClientConnectionOperator {

    // ========== ПОЛЯ ==========
    static final java.lang.String SOCKET_FACTORY_REGISTRY = "http.socket-factory-registry";
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.config.Lookup socketFactoryRegistry;
    private final org.apache.http.conn.SchemePortResolver schemePortResolver;
    private final org.apache.http.conn.DnsResolver dnsResolver;

    // ========== МЕТОДЫ ==========

    HttpClientConnectionOperator(org.apache.http.config.Lookup arg0, org.apache.http.conn.SchemePortResolver arg1, org.apache.http.conn.DnsResolver arg2) {
        // Байткод инструкций: 33
        // Строковые константы: "Socket factory registry"
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.conn.HttpClientConnectionOperator.log, org.apache.http.impl.conn.HttpClientConnectionOperator.socketFactoryRegistry, org.apache.http.impl.conn.DefaultSchemePortResolver.INSTANCE, org.apache.http.impl.conn.HttpClientConnectionOperator.schemePortResolver, org.apache.http.impl.conn.SystemDefaultDnsResolver.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.http.config.Lookup getSocketFactoryRegistry(org.apache.http.protocol.HttpContext arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "http.socket-factory-registry"
        // Вызовы методов: org.apache.http.protocol.HttpContext.getAttribute
        // Доступ к полям: org.apache.http.impl.conn.HttpClientConnectionOperator.socketFactoryRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void connect(org.apache.http.conn.ManagedHttpClientConnection arg0, org.apache.http.HttpHost arg1, java.net.InetSocketAddress arg2, int arg3, org.apache.http.config.SocketConfig arg4, org.apache.http.protocol.HttpContext arg5) throws java.io.IOException {
        // Байткод инструкций: 214
        // Строковые константы: " protocol is not supported", "Connecting to ", "Connection established " и еще 4
        // Вызовы методов: org.apache.http.impl.conn.HttpClientConnectionOperator.getSocketFactoryRegistry, org.apache.http.HttpHost.getSchemeName, org.apache.http.config.Lookup.lookup, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.conn.HttpClientConnectionOperator.dnsResolver, org.apache.http.impl.conn.HttpClientConnectionOperator.schemePortResolver, org.apache.http.impl.conn.HttpClientConnectionOperator.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void upgrade(org.apache.http.conn.ManagedHttpClientConnection arg0, org.apache.http.HttpHost arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException {
        // Байткод инструкций: 69
        // Строковые константы: " protocol is not supported", " protocol does not support con..."
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.adapt, org.apache.http.impl.conn.HttpClientConnectionOperator.getSocketFactoryRegistry, org.apache.http.HttpHost.getSchemeName, org.apache.http.config.Lookup.lookup, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.http.impl.conn.HttpClientConnectionOperator.schemePortResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
