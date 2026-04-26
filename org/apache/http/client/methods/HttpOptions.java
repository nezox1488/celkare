package org.apache.http.client.methods;

// Декомпилировано с демаппингом из: org/apache/http/client/methods/HttpOptions.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpOptions extends org.apache.http.client.methods.HttpRequestBase {

    // ========== ПОЛЯ ==========
    public static final java.lang.String METHOD_NAME = "OPTIONS";

    // ========== МЕТОДЫ ==========

    public HttpOptions() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.client.methods.HttpRequestBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpOptions(java.net.URI arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.client.methods.HttpRequestBase.<init>, org.apache.http.client.methods.HttpOptions.setURI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpOptions(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.client.methods.HttpRequestBase.<init>, java.net.URI.create, org.apache.http.client.methods.HttpOptions.setURI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getMethod() {
        // Байткод инструкций: 2
        // Строковые константы: "OPTIONS"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getAllowedMethods(org.apache.http.HttpResponse arg0) {
        // Байткод инструкций: 49
        // Строковые константы: "HTTP response", "Allow"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.headerIterator, java.util.HashSet.<init>, org.apache.http.HeaderIterator.hasNext, org.apache.http.HeaderIterator.nextHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
