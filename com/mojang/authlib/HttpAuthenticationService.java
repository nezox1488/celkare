package com.mojang.authlib;

// Декомпилировано с демаппингом из: com/mojang/authlib/HttpAuthenticationService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class HttpAuthenticationService extends com.mojang.authlib.BaseAuthenticationService {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final java.net.Proxy proxy;

    // ========== МЕТОДЫ ==========

    protected HttpAuthenticationService(java.net.Proxy arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.authlib.BaseAuthenticationService.<init>, org.apache.commons.lang3.Validate.notNull
        // Доступ к полям: com.mojang.authlib.HttpAuthenticationService.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.Proxy getProxy() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.HttpAuthenticationService.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.HttpURLConnection createUrlConnection(java.net.URL arg0) throws java.io.IOException {
        // Байткод инструкций: 30
        // Строковые константы: "Opening connection to "
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.debug
        // Доступ к полям: com.mojang.authlib.HttpAuthenticationService.LOGGER, com.mojang.authlib.HttpAuthenticationService.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String performPostRequest(java.net.URL arg0, java.lang.String arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 195
        // Строковые константы: "Content-Type", "; charset=utf-8", "Content-Length" и еще 10
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, com.mojang.authlib.HttpAuthenticationService.createUrlConnection, java.lang.String.getBytes, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.commons.io.Charsets.UTF_8, com.mojang.authlib.HttpAuthenticationService.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String performGetRequest(java.net.URL arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.authlib.HttpAuthenticationService.performGetRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String performGetRequest(java.net.URL arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 131
        // Строковые константы: "Authorization", "Reading data from ", "Successful read, server respon..." и еще 5
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, com.mojang.authlib.HttpAuthenticationService.createUrlConnection, java.net.HttpURLConnection.setRequestProperty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.mojang.authlib.HttpAuthenticationService.LOGGER, org.apache.commons.io.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.URL constantURL(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Couldn't create constant for "
        // Вызовы методов: java.net.URL.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.Error.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String buildQuery(java.util.Map arg0) {
        // Байткод инструкций: 76
        // Строковые константы: "", "UTF-8", "Unexpected exception building ..." и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.mojang.authlib.HttpAuthenticationService.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.URL concatenateURL(java.net.URL arg0, java.lang.String arg1) {
        // Байткод инструкций: 77
        // Строковые константы: "&", "?", "Could not concatenate given UR..."
        // Вызовы методов: java.net.URL.getQuery, java.lang.String.length, java.net.URL.getProtocol, java.net.URL.getHost, java.net.URL.getPort и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
