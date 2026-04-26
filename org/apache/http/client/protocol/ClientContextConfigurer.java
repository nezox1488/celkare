package org.apache.http.client.protocol;

// Декомпилировано с демаппингом из: org/apache/http/client/protocol/ClientContextConfigurer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ClientContextConfigurer implements org.apache.http.client.protocol.ClientContext {

    // ========== ПОЛЯ ==========
    private final org.apache.http.protocol.HttpContext context;

    // ========== МЕТОДЫ ==========

    public ClientContextConfigurer(org.apache.http.protocol.HttpContext arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP context"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.client.protocol.ClientContextConfigurer.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCookieSpecRegistry(org.apache.http.cookie.CookieSpecRegistry arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "http.cookiespec-registry"
        // Вызовы методов: org.apache.http.protocol.HttpContext.setAttribute
        // Доступ к полям: org.apache.http.client.protocol.ClientContextConfigurer.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAuthSchemeRegistry(org.apache.http.auth.AuthSchemeRegistry arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "http.authscheme-registry"
        // Вызовы методов: org.apache.http.protocol.HttpContext.setAttribute
        // Доступ к полям: org.apache.http.client.protocol.ClientContextConfigurer.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCookieStore(org.apache.http.client.CookieStore arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "http.cookie-store"
        // Вызовы методов: org.apache.http.protocol.HttpContext.setAttribute
        // Доступ к полям: org.apache.http.client.protocol.ClientContextConfigurer.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCredentialsProvider(org.apache.http.client.CredentialsProvider arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "http.auth.credentials-provider"
        // Вызовы методов: org.apache.http.protocol.HttpContext.setAttribute
        // Доступ к полям: org.apache.http.client.protocol.ClientContextConfigurer.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
