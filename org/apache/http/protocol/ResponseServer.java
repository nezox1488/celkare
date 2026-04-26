package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/ResponseServer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ResponseServer implements org.apache.http.HttpResponseInterceptor {

    // ========== ПОЛЯ ==========
    private final java.lang.String originServer;

    // ========== МЕТОДЫ ==========

    public ResponseServer(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.protocol.ResponseServer.originServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ResponseServer() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.ResponseServer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 18
        // Строковые константы: "HTTP response", "Server", "Server"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.containsHeader, org.apache.http.HttpResponse.addHeader
        // Доступ к полям: org.apache.http.protocol.ResponseServer.originServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
