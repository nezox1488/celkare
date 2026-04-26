package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/DefaultProxyRoutePlanner.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultProxyRoutePlanner extends org.apache.http.impl.conn.DefaultRoutePlanner {

    // ========== ПОЛЯ ==========
    private final org.apache.http.HttpHost proxy;

    // ========== МЕТОДЫ ==========

    public DefaultProxyRoutePlanner(org.apache.http.HttpHost arg0, org.apache.http.conn.SchemePortResolver arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "Proxy host"
        // Вызовы методов: org.apache.http.impl.conn.DefaultRoutePlanner.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.conn.DefaultProxyRoutePlanner.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultProxyRoutePlanner(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.DefaultProxyRoutePlanner.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.HttpHost determineProxy(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.DefaultProxyRoutePlanner.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
