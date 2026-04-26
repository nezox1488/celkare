package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/RequestContent.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RequestContent implements org.apache.http.HttpRequestInterceptor {

    // ========== ПОЛЯ ==========
    private final boolean overwrite;

    // ========== МЕТОДЫ ==========

    public RequestContent() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.RequestContent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RequestContent(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.protocol.RequestContent.overwrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpRequest arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 118
        // Строковые константы: "HTTP request", "Transfer-Encoding", "Content-Length" и еще 12
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpRequest.removeHeaders, org.apache.http.HttpRequest.containsHeader, org.apache.http.ProtocolException.<init>, org.apache.http.HttpRequest.getRequestLine и другие...
        // Доступ к полям: org.apache.http.protocol.RequestContent.overwrite, org.apache.http.HttpVersion.HTTP_1_0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
