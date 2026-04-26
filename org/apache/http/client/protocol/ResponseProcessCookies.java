package org.apache.http.client.protocol;

// Декомпилировано с демаппингом из: org/apache/http/client/protocol/ResponseProcessCookies.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ResponseProcessCookies implements org.apache.http.HttpResponseInterceptor {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;

    // ========== МЕТОДЫ ==========

    public ResponseProcessCookies() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.client.protocol.ResponseProcessCookies.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 69
        // Строковые константы: "HTTP request", "HTTP context", "Cookie spec not specified in H..." и еще 4
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.protocol.HttpClientContext.adapt, org.apache.http.client.protocol.HttpClientContext.getCookieSpec, org.apache.commons.logging.Log.debug, org.apache.http.client.protocol.HttpClientContext.getCookieStore и другие...
        // Доступ к полям: org.apache.http.client.protocol.ResponseProcessCookies.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processCookies(org.apache.http.HeaderIterator arg0, org.apache.http.cookie.CookieSpec arg1, org.apache.http.cookie.CookieOrigin arg2, org.apache.http.client.CookieStore arg3) {
        // Байткод инструкций: 105
        // Строковые константы: "Cookie accepted [", "]", "Cookie rejected [" и еще 3
        // Вызовы методов: org.apache.http.HeaderIterator.hasNext, org.apache.http.HeaderIterator.nextHeader, org.apache.http.cookie.CookieSpec.parse, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.http.client.protocol.ResponseProcessCookies.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String formatCooke(org.apache.http.cookie.Cookie arg0) {
        // Байткод инструкций: 81
        // Строковые константы: "="", "...", """ и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.http.cookie.Cookie.getName, java.lang.StringBuilder.append, org.apache.http.cookie.Cookie.getValue, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
