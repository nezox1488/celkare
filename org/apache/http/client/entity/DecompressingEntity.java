package org.apache.http.client.entity;

// Декомпилировано с демаппингом из: org/apache/http/client/entity/DecompressingEntity.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

abstract class DecompressingEntity extends org.apache.http.entity.HttpEntityWrapper {

    // ========== ПОЛЯ ==========
    private static final int BUFFER_SIZE = 2048;
    private java.io.InputStream content;

    // ========== МЕТОДЫ ==========

    public DecompressingEntity(org.apache.http.HttpEntity arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.entity.HttpEntityWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.io.InputStream decorate(java.io.InputStream arg0) throws java.io.IOException;

    private java.io.InputStream getDecompressingStream() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.HttpEntity.getContent, org.apache.http.client.entity.LazyDecompressingInputStream.<init>
        // Доступ к полям: org.apache.http.client.entity.DecompressingEntity.wrappedEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.InputStream getContent() throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.http.HttpEntity.isStreaming, org.apache.http.client.entity.DecompressingEntity.getDecompressingStream
        // Доступ к полям: org.apache.http.client.entity.DecompressingEntity.wrappedEntity, org.apache.http.client.entity.DecompressingEntity.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 38
        // Строковые константы: "Output stream"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.entity.DecompressingEntity.getContent, java.io.InputStream.read, java.io.OutputStream.write, java.io.InputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
