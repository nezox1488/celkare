package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/RequestExpectContinue.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RequestExpectContinue implements org.apache.http.HttpRequestInterceptor {

    // ========== ПОЛЯ ==========
    private final boolean activeByDefault;

    // ========== МЕТОДЫ ==========

    public RequestExpectContinue() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.RequestExpectContinue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RequestExpectContinue(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.protocol.RequestExpectContinue.activeByDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpRequest arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 45
        // Строковые константы: "HTTP request", "Expect", "http.protocol.expect-continue" и еще 2
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpRequest.containsHeader, org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getProtocolVersion, org.apache.http.HttpEntityEnclosingRequest.getEntity
        // Доступ к полям: org.apache.http.HttpVersion.HTTP_1_0, org.apache.http.protocol.RequestExpectContinue.activeByDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
