package org.apache.http.auth;

// Декомпилировано с демаппингом из: org/apache/http/auth/BasicUserPrincipal.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class BasicUserPrincipal implements java.security.Principal, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2266305184969850467;
    private final java.lang.String username;

    // ========== МЕТОДЫ ==========

    public BasicUserPrincipal(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "User name"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.auth.BasicUserPrincipal.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.BasicUserPrincipal.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.util.LangUtils.hashCode
        // Доступ к полям: org.apache.http.auth.BasicUserPrincipal.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.http.util.LangUtils.equals
        // Доступ к полям: org.apache.http.auth.BasicUserPrincipal.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: "[principal: ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.auth.BasicUserPrincipal.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
