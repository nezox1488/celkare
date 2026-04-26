package org.apache.http.conn.scheme;

// Декомпилировано с демаппингом из: org/apache/http/conn/scheme/SchemeRegistry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class SchemeRegistry {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ConcurrentHashMap registeredSchemes;

    // ========== МЕТОДЫ ==========

    public SchemeRegistry() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.http.conn.scheme.SchemeRegistry.registeredSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.apache.http.conn.scheme.Scheme getScheme(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Scheme '", "' not registered."
        // Вызовы методов: org.apache.http.conn.scheme.SchemeRegistry.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.conn.scheme.Scheme getScheme(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Host"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpHost.getSchemeName, org.apache.http.conn.scheme.SchemeRegistry.getScheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.conn.scheme.Scheme get(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Scheme name"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.concurrent.ConcurrentHashMap.get
        // Доступ к полям: org.apache.http.conn.scheme.SchemeRegistry.registeredSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.conn.scheme.Scheme register(org.apache.http.conn.scheme.Scheme arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Scheme"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.conn.scheme.Scheme.getName, java.util.concurrent.ConcurrentHashMap.put
        // Доступ к полям: org.apache.http.conn.scheme.SchemeRegistry.registeredSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.conn.scheme.Scheme unregister(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Scheme name"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.concurrent.ConcurrentHashMap.remove
        // Доступ к полям: org.apache.http.conn.scheme.SchemeRegistry.registeredSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.List getSchemeNames() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.keySet, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.http.conn.scheme.SchemeRegistry.registeredSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setItems(java.util.Map arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.clear, java.util.concurrent.ConcurrentHashMap.putAll
        // Доступ к полям: org.apache.http.conn.scheme.SchemeRegistry.registeredSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
