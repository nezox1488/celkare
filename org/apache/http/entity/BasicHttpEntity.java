package org.apache.http.entity;

// Декомпилировано с демаппингом из: org/apache/http/entity/BasicHttpEntity.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicHttpEntity extends org.apache.http.entity.AbstractHttpEntity {

    // ========== ПОЛЯ ==========
    private java.io.InputStream content;
    private long length;

    // ========== МЕТОДЫ ==========

    public BasicHttpEntity() {
        // Байткод инструкций: 6
        // Числовые константы: -1
        // Вызовы методов: org.apache.http.entity.AbstractHttpEntity.<init>
        // Доступ к полям: org.apache.http.entity.BasicHttpEntity.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getContentLength() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.entity.BasicHttpEntity.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.io.InputStream getContent() throws java.lang.IllegalStateException {
        // Байткод инструкций: 13
        // Строковые константы: "Content has not been provided"
        // Вызовы методов: org.apache.http.util.Asserts.check
        // Доступ к полям: org.apache.http.entity.BasicHttpEntity.content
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

    public void setContentLength(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.entity.BasicHttpEntity.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContent(java.io.InputStream arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.entity.BasicHttpEntity.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 38
        // Строковые константы: "Output stream"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.entity.BasicHttpEntity.getContent, java.io.InputStream.read, java.io.OutputStream.write, java.io.InputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isStreaming() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.http.entity.BasicHttpEntity.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
