package org.apache.http.auth;

// Декомпилировано с демаппингом из: org/apache/http/auth/NTCredentials.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class NTCredentials implements org.apache.http.auth.Credentials, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7385699315228907265;
    private final org.apache.http.auth.NTUserPrincipal principal;
    private final java.lang.String password;
    private final java.lang.String workstation;

    // ========== МЕТОДЫ ==========

    public NTCredentials(java.lang.String arg0) {
        // Байткод инструкций: 72
        // Строковые константы: "Username:password string"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, java.lang.String.indexOf, java.lang.String.substring, java.lang.String.toUpperCase и другие...
        // Доступ к полям: org.apache.http.auth.NTCredentials.password, java.util.Locale.ENGLISH, org.apache.http.auth.NTCredentials.principal, org.apache.http.auth.NTCredentials.workstation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NTCredentials(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 30
        // Строковые константы: "User name"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.auth.NTUserPrincipal.<init>, java.lang.String.toUpperCase
        // Доступ к полям: org.apache.http.auth.NTCredentials.principal, org.apache.http.auth.NTCredentials.password, java.util.Locale.ENGLISH, org.apache.http.auth.NTCredentials.workstation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.security.Principal getUserPrincipal() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.NTCredentials.principal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUserName() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.auth.NTUserPrincipal.getUsername
        // Доступ к полям: org.apache.http.auth.NTCredentials.principal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPassword() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.NTCredentials.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDomain() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.auth.NTUserPrincipal.getDomain
        // Доступ к полям: org.apache.http.auth.NTCredentials.principal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getWorkstation() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.NTCredentials.workstation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.util.LangUtils.hashCode
        // Доступ к полям: org.apache.http.auth.NTCredentials.principal, org.apache.http.auth.NTCredentials.workstation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.http.util.LangUtils.equals
        // Доступ к полям: org.apache.http.auth.NTCredentials.principal, org.apache.http.auth.NTCredentials.workstation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 29
        // Строковые константы: "[principal: ", "][workstation: ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.auth.NTCredentials.principal, org.apache.http.auth.NTCredentials.workstation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
