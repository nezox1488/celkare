package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/DefaultHttpRoutePlanner.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultHttpRoutePlanner implements org.apache.http.conn.routing.HttpRoutePlanner {

    // ========== ПОЛЯ ==========
    protected final org.apache.http.conn.scheme.SchemeRegistry schemeRegistry;

    // ========== МЕТОДЫ ==========

    public DefaultHttpRoutePlanner(org.apache.http.conn.scheme.SchemeRegistry arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "Scheme registry"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.conn.DefaultHttpRoutePlanner.schemeRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.routing.HttpRoute determineRoute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException {
        // Байткод инструкций: 67
        // Строковые константы: "HTTP request", "Target host"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpRequest.getParams, org.apache.http.conn.params.ConnRouteParams.getForcedRoute, org.apache.http.util.Asserts.notNull, org.apache.http.conn.params.ConnRouteParams.getLocalAddress и другие...
        // Доступ к полям: org.apache.http.impl.conn.DefaultHttpRoutePlanner.schemeRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
