package org.apache.http.util;

// Декомпилировано с демаппингом из: org/apache/http/util/EntityUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class EntityUtils {

    // ========== МЕТОДЫ ==========

    private EntityUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void consumeQuietly(org.apache.http.HttpEntity arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.util.EntityUtils.consume
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void consume(org.apache.http.HttpEntity arg0) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.HttpEntity.isStreaming, org.apache.http.HttpEntity.getContent, java.io.InputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void updateEntity(org.apache.http.HttpResponse arg0, org.apache.http.HttpEntity arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Строковые константы: "Response"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.getEntity, org.apache.http.util.EntityUtils.consume, org.apache.http.HttpResponse.setEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static byte[] toByteArray(org.apache.http.HttpEntity arg0) throws java.io.IOException {
        // Байткод инструкций: 71
        // Строковые константы: "Entity", "HTTP entity too large to be bu..."
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpEntity.getContent, org.apache.http.HttpEntity.getContentLength, org.apache.http.util.Args.check, org.apache.http.util.ByteArrayBuffer.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getContentCharSet(org.apache.http.HttpEntity arg0) throws org.apache.http.ParseException {
        // Байткод инструкций: 30
        // Строковые константы: "Entity", "charset"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpEntity.getContentType, org.apache.http.Header.getElements, org.apache.http.HeaderElement.getParameterByName, org.apache.http.NameValuePair.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getContentMimeType(org.apache.http.HttpEntity arg0) throws org.apache.http.ParseException {
        // Байткод инструкций: 24
        // Строковые константы: "Entity"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpEntity.getContentType, org.apache.http.Header.getElements, org.apache.http.HeaderElement.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(org.apache.http.HttpEntity arg0, java.nio.charset.Charset arg1) throws java.io.IOException, org.apache.http.ParseException {
        // Байткод инструкций: 109
        // Строковые константы: "Entity", "HTTP entity too large to be bu..."
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpEntity.getContent, org.apache.http.HttpEntity.getContentLength, org.apache.http.util.Args.check, org.apache.http.entity.ContentType.get и другие...
        // Доступ к полям: org.apache.http.protocol.HTTP.DEF_CONTENT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(org.apache.http.HttpEntity arg0, java.lang.String arg1) throws java.io.IOException, org.apache.http.ParseException {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.charset.Charset.forName, org.apache.http.util.EntityUtils.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(org.apache.http.HttpEntity arg0) throws java.io.IOException, org.apache.http.ParseException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.util.EntityUtils.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
