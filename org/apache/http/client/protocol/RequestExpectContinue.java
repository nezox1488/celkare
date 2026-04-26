package org.apache.http.client.protocol;

// Декомпилировано с демаппингом из: org/apache/http/client/protocol/RequestExpectContinue.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RequestExpectContinue implements org.apache.http.HttpRequestInterceptor {

    // ========== МЕТОДЫ ==========

    public RequestExpectContinue() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpRequest arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 45
        // Строковые константы: "HTTP request", "Expect", "Expect" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpRequest.containsHeader, org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getProtocolVersion, org.apache.http.HttpEntityEnclosingRequest.getEntity
        // Доступ к полям: org.apache.http.HttpVersion.HTTP_1_0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
