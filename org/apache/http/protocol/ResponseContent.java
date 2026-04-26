package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/ResponseContent.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ResponseContent implements org.apache.http.HttpResponseInterceptor {

    // ========== ПОЛЯ ==========
    private final boolean overwrite;

    // ========== МЕТОДЫ ==========

    public ResponseContent() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.ResponseContent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ResponseContent(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.protocol.ResponseContent.overwrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 116
        // Строковые константы: "HTTP response", "Transfer-Encoding", "Content-Length" и еще 11
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.removeHeaders, org.apache.http.HttpResponse.containsHeader, org.apache.http.ProtocolException.<init>, org.apache.http.HttpResponse.getStatusLine и другие...
        // Доступ к полям: org.apache.http.protocol.ResponseContent.overwrite, org.apache.http.HttpVersion.HTTP_1_0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
