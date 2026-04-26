package org.apache.http.entity;

// Декомпилировано с демаппингом из: org/apache/http/entity/AbstractHttpEntity.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractHttpEntity implements org.apache.http.HttpEntity {

    // ========== ПОЛЯ ==========
    protected static final int OUTPUT_BUFFER_SIZE = 4096;
    protected org.apache.http.Header contentType;
    protected org.apache.http.Header contentEncoding;
    protected boolean chunked;

    // ========== МЕТОДЫ ==========

    protected AbstractHttpEntity() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.Header getContentType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.entity.AbstractHttpEntity.contentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header getContentEncoding() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.entity.AbstractHttpEntity.contentEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isChunked() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.entity.AbstractHttpEntity.chunked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setContentType(org.apache.http.Header arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.entity.AbstractHttpEntity.contentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentType(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Content-Type"
        // Вызовы методов: org.apache.http.message.BasicHeader.<init>, org.apache.http.entity.AbstractHttpEntity.setContentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentEncoding(org.apache.http.Header arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.entity.AbstractHttpEntity.contentEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentEncoding(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Content-Encoding"
        // Вызовы методов: org.apache.http.message.BasicHeader.<init>, org.apache.http.entity.AbstractHttpEntity.setContentEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setChunked(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.entity.AbstractHttpEntity.chunked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void consumeContent() throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
