package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/SystemDefaultHttpClient.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SystemDefaultHttpClient extends org.apache.http.impl.client.DefaultHttpClient {

    // ========== МЕТОДЫ ==========

    public SystemDefaultHttpClient(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.DefaultHttpClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SystemDefaultHttpClient() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.DefaultHttpClient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.conn.ClientConnectionManager createClientConnectionManager() {
        // Байткод инструкций: 31
        // Строковые константы: "http.keepAlive", "true", "true" и еще 2
        // Вызовы методов: org.apache.http.impl.conn.SchemeRegistryFactory.createSystemDefault, org.apache.http.impl.conn.PoolingClientConnectionManager.<init>, java.lang.System.getProperty, java.lang.String.equalsIgnoreCase, java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.conn.routing.HttpRoutePlanner createHttpRoutePlanner() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.client.SystemDefaultHttpClient.getConnectionManager, org.apache.http.conn.ClientConnectionManager.getSchemeRegistry, java.net.ProxySelector.getDefault, org.apache.http.impl.conn.ProxySelectorRoutePlanner.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.ConnectionReuseStrategy createConnectionReuseStrategy() {
        // Байткод инструкций: 17
        // Строковые константы: "http.keepAlive", "true", "true"
        // Вызовы методов: java.lang.System.getProperty, java.lang.String.equalsIgnoreCase, org.apache.http.impl.DefaultConnectionReuseStrategy.<init>, org.apache.http.impl.NoConnectionReuseStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
