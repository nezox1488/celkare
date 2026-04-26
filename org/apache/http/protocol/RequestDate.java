package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/RequestDate.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RequestDate implements org.apache.http.HttpRequestInterceptor {

    // ========== ПОЛЯ ==========
    private static final org.apache.http.protocol.HttpDateGenerator DATE_GENERATOR;

    // ========== МЕТОДЫ ==========

    public RequestDate() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpRequest arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 20
        // Строковые константы: "HTTP request", "Date", "Date"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpRequest.containsHeader, org.apache.http.protocol.HttpDateGenerator.getCurrentDate, org.apache.http.HttpRequest.setHeader
        // Доступ к полям: org.apache.http.protocol.RequestDate.DATE_GENERATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
