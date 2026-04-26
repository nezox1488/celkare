package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/ResponseDate.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ResponseDate implements org.apache.http.HttpResponseInterceptor {

    // ========== ПОЛЯ ==========
    private static final org.apache.http.protocol.HttpDateGenerator DATE_GENERATOR;

    // ========== МЕТОДЫ ==========

    public ResponseDate() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 24
        // Строковые константы: "HTTP response", "Date", "Date"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.getStatusLine, org.apache.http.StatusLine.getStatusCode, org.apache.http.HttpResponse.containsHeader, org.apache.http.protocol.HttpDateGenerator.getCurrentDate
        // Доступ к полям: org.apache.http.protocol.ResponseDate.DATE_GENERATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
