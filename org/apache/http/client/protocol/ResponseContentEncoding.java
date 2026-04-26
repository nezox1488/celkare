package org.apache.http.client.protocol;

// Декомпилировано с демаппингом из: org/apache/http/client/protocol/ResponseContentEncoding.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ResponseContentEncoding implements org.apache.http.HttpResponseInterceptor {

    // ========== ПОЛЯ ==========
    public static final java.lang.String UNCOMPRESSED = "http.client.response.uncompressed";

    // ========== МЕТОДЫ ==========

    public ResponseContentEncoding() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 107
        // Строковые константы: "gzip", "x-gzip", "deflate" и еще 5
        // Вызовы методов: org.apache.http.HttpResponse.getEntity, org.apache.http.HttpEntity.getContentLength, org.apache.http.HttpEntity.getContentEncoding, org.apache.http.Header.getElements, org.apache.http.HeaderElement.getName и другие...
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
