package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/DefaultRoutePlanner.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultRoutePlanner implements org.apache.http.conn.routing.HttpRoutePlanner {

    // ========== ПОЛЯ ==========
    private final org.apache.http.conn.SchemePortResolver schemePortResolver;

    // ========== МЕТОДЫ ==========

    public DefaultRoutePlanner(org.apache.http.conn.SchemePortResolver arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.conn.DefaultSchemePortResolver.INSTANCE, org.apache.http.impl.conn.DefaultRoutePlanner.schemePortResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.routing.HttpRoute determineRoute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException {
        // Байткод инструкций: 82
        // Строковые константы: "Target host", "Request", "https"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.protocol.HttpClientContext.adapt, org.apache.http.client.protocol.HttpClientContext.getRequestConfig, org.apache.http.client.config.RequestConfig.getLocalAddress, org.apache.http.client.config.RequestConfig.getProxy и другие...
        // Доступ к полям: org.apache.http.impl.conn.DefaultRoutePlanner.schemePortResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.HttpHost determineProxy(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
