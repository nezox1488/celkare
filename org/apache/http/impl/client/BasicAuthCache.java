package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/BasicAuthCache.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicAuthCache implements org.apache.http.client.AuthCache {

    // ========== ПОЛЯ ==========
    private final java.util.HashMap map;
    private final org.apache.http.conn.SchemePortResolver schemePortResolver;

    // ========== МЕТОДЫ ==========

    public BasicAuthCache(org.apache.http.conn.SchemePortResolver arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: org.apache.http.impl.client.BasicAuthCache.map, org.apache.http.impl.conn.DefaultSchemePortResolver.INSTANCE, org.apache.http.impl.client.BasicAuthCache.schemePortResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicAuthCache() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.BasicAuthCache.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.HttpHost getKey(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.http.HttpHost.getPort, org.apache.http.conn.SchemePortResolver.resolve, org.apache.http.HttpHost.getHostName, org.apache.http.HttpHost.getSchemeName, org.apache.http.HttpHost.<init>
        // Доступ к полям: org.apache.http.impl.client.BasicAuthCache.schemePortResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(org.apache.http.HttpHost arg0, org.apache.http.auth.AuthScheme arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "HTTP host"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.client.BasicAuthCache.getKey, java.util.HashMap.put
        // Доступ к полям: org.apache.http.impl.client.BasicAuthCache.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.auth.AuthScheme get(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "HTTP host"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.client.BasicAuthCache.getKey, java.util.HashMap.get
        // Доступ к полям: org.apache.http.impl.client.BasicAuthCache.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "HTTP host"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.client.BasicAuthCache.getKey, java.util.HashMap.remove
        // Доступ к полям: org.apache.http.impl.client.BasicAuthCache.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashMap.clear
        // Доступ к полям: org.apache.http.impl.client.BasicAuthCache.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashMap.toString
        // Доступ к полям: org.apache.http.impl.client.BasicAuthCache.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
