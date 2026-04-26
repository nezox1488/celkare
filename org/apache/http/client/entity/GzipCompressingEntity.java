package org.apache.http.client.entity;

// Декомпилировано с демаппингом из: org/apache/http/client/entity/GzipCompressingEntity.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class GzipCompressingEntity extends org.apache.http.entity.HttpEntityWrapper {

    // ========== ПОЛЯ ==========
    private static final java.lang.String GZIP_CODEC = "gzip";

    // ========== МЕТОДЫ ==========

    public GzipCompressingEntity(org.apache.http.HttpEntity arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.entity.HttpEntityWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.Header getContentEncoding() {
        // Байткод инструкций: 6
        // Строковые константы: "Content-Encoding", "gzip"
        // Вызовы методов: org.apache.http.message.BasicHeader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getContentLength() {
        // Байткод инструкций: 2
        // Числовые константы: -1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isChunked() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.io.InputStream getContent() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Строковые константы: "Output stream"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.zip.GZIPOutputStream.<init>, org.apache.http.HttpEntity.writeTo, java.util.zip.GZIPOutputStream.close
        // Доступ к полям: org.apache.http.client.entity.GzipCompressingEntity.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
