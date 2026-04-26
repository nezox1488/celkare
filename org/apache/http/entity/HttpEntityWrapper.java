package org.apache.http.entity;

// Декомпилировано с демаппингом из: org/apache/http/entity/HttpEntityWrapper.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpEntityWrapper implements org.apache.http.HttpEntity {

    // ========== ПОЛЯ ==========
    protected org.apache.http.HttpEntity wrappedEntity;

    // ========== МЕТОДЫ ==========

    public HttpEntityWrapper(org.apache.http.HttpEntity arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Wrapped entity"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.entity.HttpEntityWrapper.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isRepeatable() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.HttpEntity.isRepeatable
        // Доступ к полям: org.apache.http.entity.HttpEntityWrapper.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isChunked() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.HttpEntity.isChunked
        // Доступ к полям: org.apache.http.entity.HttpEntityWrapper.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getContentLength() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.HttpEntity.getContentLength
        // Доступ к полям: org.apache.http.entity.HttpEntityWrapper.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public org.apache.http.Header getContentType() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.HttpEntity.getContentType
        // Доступ к полям: org.apache.http.entity.HttpEntityWrapper.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header getContentEncoding() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.HttpEntity.getContentEncoding
        // Доступ к полям: org.apache.http.entity.HttpEntityWrapper.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.InputStream getContent() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.HttpEntity.getContent
        // Доступ к полям: org.apache.http.entity.HttpEntityWrapper.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.HttpEntity.writeTo
        // Доступ к полям: org.apache.http.entity.HttpEntityWrapper.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isStreaming() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.HttpEntity.isStreaming
        // Доступ к полям: org.apache.http.entity.HttpEntityWrapper.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void consumeContent() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.HttpEntity.consumeContent
        // Доступ к полям: org.apache.http.entity.HttpEntityWrapper.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
