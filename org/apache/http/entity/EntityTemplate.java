package org.apache.http.entity;

// Декомпилировано с демаппингом из: org/apache/http/entity/EntityTemplate.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class EntityTemplate extends org.apache.http.entity.AbstractHttpEntity {

    // ========== ПОЛЯ ==========
    private final org.apache.http.entity.ContentProducer contentproducer;

    // ========== МЕТОДЫ ==========

    public EntityTemplate(org.apache.http.entity.ContentProducer arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Content producer"
        // Вызовы методов: org.apache.http.entity.AbstractHttpEntity.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.entity.EntityTemplate.contentproducer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getContentLength() {
        // Байткод инструкций: 2
        // Числовые константы: -1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.io.InputStream getContent() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, org.apache.http.entity.EntityTemplate.writeTo, java.io.ByteArrayOutputStream.toByteArray, java.io.ByteArrayInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRepeatable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Строковые константы: "Output stream"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.entity.ContentProducer.writeTo
        // Доступ к полям: org.apache.http.entity.EntityTemplate.contentproducer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isStreaming() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
