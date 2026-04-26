package org.apache.http.auth;

// Декомпилировано с демаппингом из: org/apache/http/auth/UsernamePasswordCredentials.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class UsernamePasswordCredentials implements org.apache.http.auth.Credentials, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 243343858802739403;
    private final org.apache.http.auth.BasicUserPrincipal principal;
    private final java.lang.String password;

    // ========== МЕТОДЫ ==========

    public UsernamePasswordCredentials(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "Username:password string"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, java.lang.String.indexOf, java.lang.String.substring, org.apache.http.auth.BasicUserPrincipal.<init>
        // Доступ к полям: org.apache.http.auth.UsernamePasswordCredentials.principal, org.apache.http.auth.UsernamePasswordCredentials.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UsernamePasswordCredentials(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "Username"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.auth.BasicUserPrincipal.<init>
        // Доступ к полям: org.apache.http.auth.UsernamePasswordCredentials.principal, org.apache.http.auth.UsernamePasswordCredentials.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.security.Principal getUserPrincipal() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.UsernamePasswordCredentials.principal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUserName() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.auth.BasicUserPrincipal.getName
        // Доступ к полям: org.apache.http.auth.UsernamePasswordCredentials.principal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPassword() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.UsernamePasswordCredentials.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.auth.BasicUserPrincipal.hashCode
        // Доступ к полям: org.apache.http.auth.UsernamePasswordCredentials.principal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.http.util.LangUtils.equals
        // Доступ к полям: org.apache.http.auth.UsernamePasswordCredentials.principal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.auth.BasicUserPrincipal.toString
        // Доступ к полям: org.apache.http.auth.UsernamePasswordCredentials.principal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
