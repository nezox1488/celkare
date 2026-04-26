package org.apache.http.auth;

// Декомпилировано с демаппингом из: org/apache/http/auth/AuthScope.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class AuthScope {

    // ========== ПОЛЯ ==========
    public static final java.lang.String ANY_HOST;
    public static final int ANY_PORT = -1;
    public static final java.lang.String ANY_REALM;
    public static final java.lang.String ANY_SCHEME;
    public static final org.apache.http.auth.AuthScope ANY;
    private final java.lang.String scheme;
    private final java.lang.String realm;
    private final java.lang.String host;
    private final int port;

    // ========== МЕТОДЫ ==========

    public AuthScope(java.lang.String arg0, int arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.toLowerCase, java.lang.String.toUpperCase
        // Доступ к полям: org.apache.http.auth.AuthScope.ANY_HOST, java.util.Locale.ENGLISH, org.apache.http.auth.AuthScope.host, org.apache.http.auth.AuthScope.port, org.apache.http.auth.AuthScope.ANY_REALM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AuthScope(org.apache.http.HttpHost arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.HttpHost.getHostName, org.apache.http.HttpHost.getPort, org.apache.http.auth.AuthScope.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AuthScope(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.auth.AuthScope.<init>
        // Доступ к полям: org.apache.http.auth.AuthScope.ANY_REALM, org.apache.http.auth.AuthScope.ANY_SCHEME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AuthScope(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.auth.AuthScope.<init>
        // Доступ к полям: org.apache.http.auth.AuthScope.ANY_SCHEME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AuthScope(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.auth.AuthScope.<init>
        // Доступ к полям: org.apache.http.auth.AuthScope.ANY_REALM, org.apache.http.auth.AuthScope.ANY_SCHEME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AuthScope(org.apache.http.auth.AuthScope arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Scope"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.auth.AuthScope.getHost, org.apache.http.auth.AuthScope.getPort, org.apache.http.auth.AuthScope.getRealm
        // Доступ к полям: org.apache.http.auth.AuthScope.host, org.apache.http.auth.AuthScope.port, org.apache.http.auth.AuthScope.realm, org.apache.http.auth.AuthScope.scheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getHost() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.AuthScope.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPort() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.AuthScope.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getRealm() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.AuthScope.realm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getScheme() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.AuthScope.scheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int match(org.apache.http.auth.AuthScope arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: org.apache.http.util.LangUtils.equals и другие...
        // Доступ к полям: org.apache.http.auth.AuthScope.scheme, org.apache.http.auth.AuthScope.ANY_SCHEME, org.apache.http.auth.AuthScope.realm, org.apache.http.auth.AuthScope.ANY_REALM, org.apache.http.auth.AuthScope.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Object.equals, org.apache.http.util.LangUtils.equals и другие...
        // Доступ к полям: org.apache.http.auth.AuthScope.host, org.apache.http.auth.AuthScope.port, org.apache.http.auth.AuthScope.realm, org.apache.http.auth.AuthScope.scheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 70
        // Строковые константы: "<any realm>"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.toUpperCase, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.auth.AuthScope.scheme, java.util.Locale.ENGLISH, org.apache.http.auth.AuthScope.realm, org.apache.http.auth.AuthScope.host, org.apache.http.auth.AuthScope.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.util.LangUtils.hashCode
        // Доступ к полям: org.apache.http.auth.AuthScope.host, org.apache.http.auth.AuthScope.port, org.apache.http.auth.AuthScope.realm, org.apache.http.auth.AuthScope.scheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
