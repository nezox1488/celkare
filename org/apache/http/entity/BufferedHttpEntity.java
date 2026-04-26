package org.apache.http.entity;

// Декомпилировано с демаппингом из: org/apache/http/entity/BufferedHttpEntity.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BufferedHttpEntity extends org.apache.http.entity.HttpEntityWrapper {

    // ========== ПОЛЯ ==========
    private final byte[] buffer;

    // ========== МЕТОДЫ ==========

    public BufferedHttpEntity(org.apache.http.HttpEntity arg0) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.http.entity.HttpEntityWrapper.<init>, org.apache.http.HttpEntity.isRepeatable, org.apache.http.HttpEntity.getContentLength, org.apache.http.util.EntityUtils.toByteArray
        // Доступ к полям: org.apache.http.entity.BufferedHttpEntity.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getContentLength() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.entity.HttpEntityWrapper.getContentLength
        // Доступ к полям: org.apache.http.entity.BufferedHttpEntity.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.io.InputStream getContent() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.ByteArrayInputStream.<init>, org.apache.http.entity.HttpEntityWrapper.getContent
        // Доступ к полям: org.apache.http.entity.BufferedHttpEntity.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isChunked() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.entity.HttpEntityWrapper.isChunked
        // Доступ к полям: org.apache.http.entity.BufferedHttpEntity.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isRepeatable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Строковые константы: "Output stream"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.io.OutputStream.write, org.apache.http.entity.HttpEntityWrapper.writeTo
        // Доступ к полям: org.apache.http.entity.BufferedHttpEntity.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isStreaming() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.entity.HttpEntityWrapper.isStreaming
        // Доступ к полям: org.apache.http.entity.BufferedHttpEntity.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
