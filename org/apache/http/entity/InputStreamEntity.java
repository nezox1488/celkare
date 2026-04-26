package org.apache.http.entity;

// Декомпилировано с демаппингом из: org/apache/http/entity/InputStreamEntity.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class InputStreamEntity extends org.apache.http.entity.AbstractHttpEntity {

    // ========== ПОЛЯ ==========
    private final java.io.InputStream content;
    private final long length;

    // ========== МЕТОДЫ ==========

    public InputStreamEntity(java.io.InputStream arg0) {
        // Байткод инструкций: 5
        // Числовые константы: -1
        // Вызовы методов: org.apache.http.entity.InputStreamEntity.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InputStreamEntity(java.io.InputStream arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.entity.InputStreamEntity.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InputStreamEntity(java.io.InputStream arg0, org.apache.http.entity.ContentType arg1) {
        // Байткод инструкций: 6
        // Числовые константы: -1
        // Вызовы методов: org.apache.http.entity.InputStreamEntity.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InputStreamEntity(java.io.InputStream arg0, long arg1, org.apache.http.entity.ContentType arg2) {
        // Байткод инструкций: 19
        // Строковые константы: "Source input stream"
        // Вызовы методов: org.apache.http.entity.AbstractHttpEntity.<init>, org.apache.http.util.Args.notNull, org.apache.http.entity.ContentType.toString, org.apache.http.entity.InputStreamEntity.setContentType
        // Доступ к полям: org.apache.http.entity.InputStreamEntity.content, org.apache.http.entity.InputStreamEntity.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isRepeatable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getContentLength() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.entity.InputStreamEntity.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.io.InputStream getContent() throws java.io.IOException {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.entity.InputStreamEntity.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 77
        // Строковые константы: "Output stream"
        // Числовые константы: 4096
        // Вызовы методов: org.apache.http.util.Args.notNull, java.io.InputStream.read, java.io.OutputStream.write, java.lang.Math.min, java.io.InputStream.close и другие...
        // Доступ к полям: org.apache.http.entity.InputStreamEntity.content, org.apache.http.entity.InputStreamEntity.length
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
