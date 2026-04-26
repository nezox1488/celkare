package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/InternalHttpClient$1.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class InternalHttpClient$1 implements org.apache.http.conn.ClientConnectionManager {

    // ========== ПОЛЯ ==========
    final org.apache.http.impl.client.InternalHttpClient this$0;

    // ========== МЕТОДЫ ==========

    InternalHttpClient$1(org.apache.http.impl.client.InternalHttpClient arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.client.InternalHttpClient$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.InternalHttpClient.access$000, org.apache.http.conn.HttpClientConnectionManager.shutdown
        // Доступ к полям: org.apache.http.impl.client.InternalHttpClient$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.ClientConnectionRequest requestConnection(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void releaseConnection(org.apache.http.conn.ManagedClientConnection arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.scheme.SchemeRegistry getSchemeRegistry() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void closeIdleConnections(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.InternalHttpClient.access$000, org.apache.http.conn.HttpClientConnectionManager.closeIdleConnections
        // Доступ к полям: org.apache.http.impl.client.InternalHttpClient$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeExpiredConnections() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.InternalHttpClient.access$000, org.apache.http.conn.HttpClientConnectionManager.closeExpiredConnections
        // Доступ к полям: org.apache.http.impl.client.InternalHttpClient$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
