package org.apache.http.impl;

// Декомпилировано с демаппингом из: org/apache/http/impl/DefaultHttpRequestFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultHttpRequestFactory implements org.apache.http.HttpRequestFactory {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.DefaultHttpRequestFactory INSTANCE;
    private static final java.lang.String[] RFC2616_COMMON_METHODS;
    private static final java.lang.String[] RFC2616_ENTITY_ENC_METHODS;
    private static final java.lang.String[] RFC2616_SPECIAL_METHODS;

    // ========== МЕТОДЫ ==========

    public DefaultHttpRequestFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isOneOf(java.lang.String[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.HttpRequest newHttpRequest(org.apache.http.RequestLine arg0) throws org.apache.http.MethodNotSupportedException {
        // Байткод инструкций: 49
        // Строковые константы: "Request line", " method not supported"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.RequestLine.getMethod, org.apache.http.impl.DefaultHttpRequestFactory.isOneOf, org.apache.http.message.BasicHttpRequest.<init>, org.apache.http.message.BasicHttpEntityEnclosingRequest.<init>
        // Доступ к полям: org.apache.http.impl.DefaultHttpRequestFactory.RFC2616_COMMON_METHODS, org.apache.http.impl.DefaultHttpRequestFactory.RFC2616_ENTITY_ENC_METHODS, org.apache.http.impl.DefaultHttpRequestFactory.RFC2616_SPECIAL_METHODS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpRequest newHttpRequest(java.lang.String arg0, java.lang.String arg1) throws org.apache.http.MethodNotSupportedException {
        // Байткод инструкций: 45
        // Строковые константы: " method not supported"
        // Вызовы методов: org.apache.http.impl.DefaultHttpRequestFactory.isOneOf, org.apache.http.message.BasicHttpRequest.<init>, org.apache.http.message.BasicHttpEntityEnclosingRequest.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.http.impl.DefaultHttpRequestFactory.RFC2616_COMMON_METHODS, org.apache.http.impl.DefaultHttpRequestFactory.RFC2616_ENTITY_ENC_METHODS, org.apache.http.impl.DefaultHttpRequestFactory.RFC2616_SPECIAL_METHODS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
