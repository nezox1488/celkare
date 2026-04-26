package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/PoolingHttpClientConnectionManager$InternalConnectionFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class PoolingHttpClientConnectionManager$InternalConnectionFactory implements org.apache.http.pool.ConnFactory {

    // ========== ПОЛЯ ==========
    private final org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData configData;
    private final org.apache.http.conn.HttpConnectionFactory connFactory;

    // ========== МЕТОДЫ ==========

    PoolingHttpClientConnectionManager$InternalConnectionFactory(org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData arg0, org.apache.http.conn.HttpConnectionFactory arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.<init>
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$InternalConnectionFactory.configData, org.apache.http.impl.conn.ManagedHttpClientConnectionFactory.INSTANCE, org.apache.http.impl.conn.PoolingHttpClientConnectionManager$InternalConnectionFactory.connFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.ManagedHttpClientConnection create(org.apache.http.conn.routing.HttpRoute arg0) throws java.io.IOException {
        // Байткод инструкций: 40
        // Вызовы методов: org.apache.http.conn.routing.HttpRoute.getProxyHost, org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.getConnectionConfig, org.apache.http.conn.routing.HttpRoute.getTargetHost, org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.getDefaultConnectionConfig, org.apache.http.conn.HttpConnectionFactory.create
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$InternalConnectionFactory.configData, org.apache.http.config.ConnectionConfig.DEFAULT, org.apache.http.impl.conn.PoolingHttpClientConnectionManager$InternalConnectionFactory.connFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object create(java.lang.Object arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$InternalConnectionFactory.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
