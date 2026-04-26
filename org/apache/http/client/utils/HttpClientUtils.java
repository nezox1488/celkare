package org.apache.http.client.utils;

// Декомпилировано с демаппингом из: org/apache/http/client/utils/HttpClientUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpClientUtils {

    // ========== МЕТОДЫ ==========

    private HttpClientUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(org.apache.http.HttpResponse arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.HttpResponse.getEntity, org.apache.http.util.EntityUtils.consume
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(org.apache.http.client.methods.CloseableHttpResponse arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.http.client.methods.CloseableHttpResponse.getEntity, org.apache.http.util.EntityUtils.consume, org.apache.http.client.methods.CloseableHttpResponse.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void closeQuietly(org.apache.http.client.HttpClient arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.Closeable.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
