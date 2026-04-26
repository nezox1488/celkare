package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/PoolingHttpClientConnectionManager$ConfigData.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class PoolingHttpClientConnectionManager$ConfigData {

    // ========== ПОЛЯ ==========
    private final java.util.Map socketConfigMap;
    private final java.util.Map connectionConfigMap;
    private volatile org.apache.http.config.SocketConfig defaultSocketConfig;
    private volatile org.apache.http.config.ConnectionConfig defaultConnectionConfig;

    // ========== МЕТОДЫ ==========

    PoolingHttpClientConnectionManager$ConfigData() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.socketConfigMap, org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.connectionConfigMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.config.SocketConfig getDefaultSocketConfig() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.defaultSocketConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDefaultSocketConfig(org.apache.http.config.SocketConfig arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.defaultSocketConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.config.ConnectionConfig getDefaultConnectionConfig() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.defaultConnectionConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDefaultConnectionConfig(org.apache.http.config.ConnectionConfig arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.defaultConnectionConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.config.SocketConfig getSocketConfig(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.socketConfigMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSocketConfig(org.apache.http.HttpHost arg0, org.apache.http.config.SocketConfig arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.socketConfigMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.config.ConnectionConfig getConnectionConfig(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.connectionConfigMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setConnectionConfig(org.apache.http.HttpHost arg0, org.apache.http.config.ConnectionConfig arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$ConfigData.connectionConfigMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
