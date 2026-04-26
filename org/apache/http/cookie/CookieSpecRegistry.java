package org.apache.http.cookie;

// Декомпилировано с демаппингом из: org/apache/http/cookie/CookieSpecRegistry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class CookieSpecRegistry implements org.apache.http.config.Lookup {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ConcurrentHashMap registeredSpecs;

    // ========== МЕТОДЫ ==========

    public CookieSpecRegistry() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.http.cookie.CookieSpecRegistry.registeredSpecs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(java.lang.String arg0, org.apache.http.cookie.CookieSpecFactory arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "Name", "Cookie spec factory"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.toLowerCase, java.util.concurrent.ConcurrentHashMap.put
        // Доступ к полям: org.apache.http.cookie.CookieSpecRegistry.registeredSpecs, java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unregister(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Id"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.toLowerCase, java.util.concurrent.ConcurrentHashMap.remove
        // Доступ к полям: org.apache.http.cookie.CookieSpecRegistry.registeredSpecs, java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.cookie.CookieSpec getCookieSpec(java.lang.String arg0, org.apache.http.params.HttpParams arg1) throws java.lang.IllegalStateException {
        // Байткод инструкций: 31
        // Строковые константы: "Name", "Unsupported cookie spec: "
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.toLowerCase, java.util.concurrent.ConcurrentHashMap.get, org.apache.http.cookie.CookieSpecFactory.newInstance, java.lang.StringBuilder.<init>
        // Доступ к полям: org.apache.http.cookie.CookieSpecRegistry.registeredSpecs, java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.cookie.CookieSpec getCookieSpec(java.lang.String arg0) throws java.lang.IllegalStateException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.cookie.CookieSpecRegistry.getCookieSpec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getSpecNames() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.keySet, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.http.cookie.CookieSpecRegistry.registeredSpecs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setItems(java.util.Map arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.clear, java.util.concurrent.ConcurrentHashMap.putAll
        // Доступ к полям: org.apache.http.cookie.CookieSpecRegistry.registeredSpecs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.cookie.CookieSpecProvider lookup(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.cookie.CookieSpecRegistry$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lookup(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.cookie.CookieSpecRegistry.lookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
