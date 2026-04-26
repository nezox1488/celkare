package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/SystemDefaultCredentialsProvider.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SystemDefaultCredentialsProvider implements org.apache.http.client.CredentialsProvider {

    // ========== ПОЛЯ ==========
    private static final java.util.Map SCHEME_MAP;
    private final org.apache.http.impl.client.BasicCredentialsProvider internal;

    // ========== МЕТОДЫ ==========

    private static java.lang.String translateScheme(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.http.impl.client.SystemDefaultCredentialsProvider.SCHEME_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public SystemDefaultCredentialsProvider() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.impl.client.BasicCredentialsProvider.<init>
        // Доступ к полям: org.apache.http.impl.client.SystemDefaultCredentialsProvider.internal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCredentials(org.apache.http.auth.AuthScope arg0, org.apache.http.auth.Credentials arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.client.BasicCredentialsProvider.setCredentials
        // Доступ к полям: org.apache.http.impl.client.SystemDefaultCredentialsProvider.internal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.net.PasswordAuthentication getSystemCreds(org.apache.http.auth.AuthScope arg0, java.net.Authenticator$RequestorType arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "https", "http"
        // Вызовы методов: org.apache.http.auth.AuthScope.getHost, org.apache.http.auth.AuthScope.getPort, org.apache.http.auth.AuthScope.getScheme, org.apache.http.impl.client.SystemDefaultCredentialsProvider.translateScheme, java.net.Authenticator.requestPasswordAuthentication
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.auth.Credentials getCredentials(org.apache.http.auth.AuthScope arg0) {
        // Байткод инструкций: 82
        // Строковые константы: "Auth scope", "http.auth.ntlm.domain", "NTLM"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.client.BasicCredentialsProvider.getCredentials, org.apache.http.auth.AuthScope.getHost, org.apache.http.impl.client.SystemDefaultCredentialsProvider.getSystemCreds, java.lang.System.getProperty и другие...
        // Доступ к полям: org.apache.http.impl.client.SystemDefaultCredentialsProvider.internal, java.net.Authenticator$RequestorType.SERVER, java.net.Authenticator$RequestorType.PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.BasicCredentialsProvider.clear
        // Доступ к полям: org.apache.http.impl.client.SystemDefaultCredentialsProvider.internal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
