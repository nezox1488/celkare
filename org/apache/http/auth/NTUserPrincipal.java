package org.apache.http.auth;

// Декомпилировано с демаппингом из: org/apache/http/auth/NTUserPrincipal.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class NTUserPrincipal implements java.security.Principal, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6870169797924406894;
    private final java.lang.String username;
    private final java.lang.String domain;
    private final java.lang.String ntname;

    // ========== МЕТОДЫ ==========

    public NTUserPrincipal(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "User name"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, java.lang.String.toUpperCase, java.lang.String.length, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.http.auth.NTUserPrincipal.username, java.util.Locale.ENGLISH, org.apache.http.auth.NTUserPrincipal.domain, org.apache.http.auth.NTUserPrincipal.ntname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.NTUserPrincipal.ntname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDomain() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.NTUserPrincipal.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUsername() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.NTUserPrincipal.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.util.LangUtils.hashCode
        // Доступ к полям: org.apache.http.auth.NTUserPrincipal.username, org.apache.http.auth.NTUserPrincipal.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.http.util.LangUtils.equals
        // Доступ к полям: org.apache.http.auth.NTUserPrincipal.username, org.apache.http.auth.NTUserPrincipal.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.NTUserPrincipal.ntname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
