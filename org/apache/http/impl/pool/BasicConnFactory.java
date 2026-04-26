package org.apache.http.impl.pool;

// Декомпилировано с демаппингом из: org/apache/http/impl/pool/BasicConnFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicConnFactory implements org.apache.http.pool.ConnFactory {

    // ========== ПОЛЯ ==========
    private final javax.net.SocketFactory plainfactory;
    private final javax.net.ssl.SSLSocketFactory sslfactory;
    private final int connectTimeout;
    private final org.apache.http.config.SocketConfig sconfig;
    private final org.apache.http.HttpConnectionFactory connFactory;

    // ========== МЕТОДЫ ==========

    public BasicConnFactory(javax.net.ssl.SSLSocketFactory arg0, org.apache.http.params.HttpParams arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "HTTP params", "http.connection.timeout"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getIntParameter, org.apache.http.params.HttpParamConfig.getSocketConfig, org.apache.http.params.HttpParamConfig.getConnectionConfig
        // Доступ к полям: org.apache.http.impl.pool.BasicConnFactory.plainfactory, org.apache.http.impl.pool.BasicConnFactory.sslfactory, org.apache.http.impl.pool.BasicConnFactory.connectTimeout, org.apache.http.impl.pool.BasicConnFactory.sconfig, org.apache.http.impl.pool.BasicConnFactory.connFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicConnFactory(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.pool.BasicConnFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicConnFactory(javax.net.SocketFactory arg0, javax.net.ssl.SSLSocketFactory arg1, int arg2, org.apache.http.config.SocketConfig arg3, org.apache.http.config.ConnectionConfig arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.impl.DefaultBHttpClientConnectionFactory.<init>
        // Доступ к полям: org.apache.http.impl.pool.BasicConnFactory.plainfactory, org.apache.http.impl.pool.BasicConnFactory.sslfactory, org.apache.http.impl.pool.BasicConnFactory.connectTimeout, org.apache.http.config.SocketConfig.DEFAULT, org.apache.http.impl.pool.BasicConnFactory.sconfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicConnFactory(int arg0, org.apache.http.config.SocketConfig arg1, org.apache.http.config.ConnectionConfig arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.pool.BasicConnFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicConnFactory(org.apache.http.config.SocketConfig arg0, org.apache.http.config.ConnectionConfig arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.pool.BasicConnFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicConnFactory() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.pool.BasicConnFactory.<init>
        // Доступ к полям: org.apache.http.config.SocketConfig.DEFAULT, org.apache.http.config.ConnectionConfig.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.HttpClientConnection create(java.net.Socket arg0, org.apache.http.params.HttpParams arg1) throws java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "http.socket.buffer-size"
        // Вызовы методов: org.apache.http.params.HttpParams.getIntParameter, org.apache.http.impl.DefaultBHttpClientConnection.<init>, org.apache.http.impl.DefaultBHttpClientConnection.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpClientConnection create(org.apache.http.HttpHost arg0) throws java.io.IOException {
        // Байткод инструкций: 127
        // Строковые константы: "http", "https", " scheme is not supported" и еще 2
        // Вызовы методов: org.apache.http.HttpHost.getSchemeName, java.lang.String.equalsIgnoreCase, javax.net.SocketFactory.createSocket, java.net.Socket.<init>, javax.net.ssl.SSLSocketFactory.getDefault и другие...
        // Доступ к полям: org.apache.http.impl.pool.BasicConnFactory.plainfactory, org.apache.http.impl.pool.BasicConnFactory.sslfactory, org.apache.http.impl.pool.BasicConnFactory.sconfig, org.apache.http.impl.pool.BasicConnFactory.connectTimeout, org.apache.http.impl.pool.BasicConnFactory.connFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object create(java.lang.Object arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.pool.BasicConnFactory.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
