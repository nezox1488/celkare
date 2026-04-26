package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/DefaultSchemePortResolver.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultSchemePortResolver implements org.apache.http.conn.SchemePortResolver {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.conn.DefaultSchemePortResolver INSTANCE;

    // ========== МЕТОДЫ ==========

    public DefaultSchemePortResolver() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int resolve(org.apache.http.HttpHost arg0) throws org.apache.http.conn.UnsupportedSchemeException {
        // Байткод инструкций: 41
        // Строковые константы: "HTTP host", "http", "https" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpHost.getPort, org.apache.http.HttpHost.getSchemeName, java.lang.String.equalsIgnoreCase, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
