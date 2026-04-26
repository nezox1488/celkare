package org.apache.http.entity;

// Декомпилировано с демаппингом из: org/apache/http/entity/FileEntity.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class FileEntity extends org.apache.http.entity.AbstractHttpEntity implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected final java.io.File file;

    // ========== МЕТОДЫ ==========

    public FileEntity(java.io.File arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "File"
        // Вызовы методов: org.apache.http.entity.AbstractHttpEntity.<init>, org.apache.http.util.Args.notNull, org.apache.http.entity.FileEntity.setContentType
        // Доступ к полям: org.apache.http.entity.FileEntity.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileEntity(java.io.File arg0, org.apache.http.entity.ContentType arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "File"
        // Вызовы методов: org.apache.http.entity.AbstractHttpEntity.<init>, org.apache.http.util.Args.notNull, org.apache.http.entity.ContentType.toString, org.apache.http.entity.FileEntity.setContentType
        // Доступ к полям: org.apache.http.entity.FileEntity.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FileEntity(java.io.File arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "File"
        // Вызовы методов: org.apache.http.entity.AbstractHttpEntity.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.entity.FileEntity.file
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
        // Байткод инструкций: 4
        // Вызовы методов: java.io.File.length
        // Доступ к полям: org.apache.http.entity.FileEntity.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.io.InputStream getContent() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.FileInputStream.<init>
        // Доступ к полям: org.apache.http.entity.FileEntity.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 44
        // Строковые константы: "Output stream"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.io.FileInputStream.<init>, java.io.InputStream.read, java.io.OutputStream.write, java.io.OutputStream.flush
        // Доступ к полям: org.apache.http.entity.FileEntity.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isStreaming() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
