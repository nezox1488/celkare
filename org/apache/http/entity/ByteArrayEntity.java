package org.apache.http.entity;

// Декомпилировано с демаппингом из: org/apache/http/entity/ByteArrayEntity.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ByteArrayEntity extends org.apache.http.entity.AbstractHttpEntity implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected final byte[] content;
    private final byte[] config6;
    private final int off;
    private final int len;

    // ========== МЕТОДЫ ==========

    public ByteArrayEntity(byte[] arg0, org.apache.http.entity.ContentType arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "Source byte array"
        // Вызовы методов: org.apache.http.entity.AbstractHttpEntity.<init>, org.apache.http.util.Args.notNull, org.apache.http.entity.ContentType.toString, org.apache.http.entity.ByteArrayEntity.setContentType
        // Доступ к полям: org.apache.http.entity.ByteArrayEntity.content, org.apache.http.entity.ByteArrayEntity.b, org.apache.http.entity.ByteArrayEntity.off, org.apache.http.entity.ByteArrayEntity.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayEntity(byte[] arg0, int arg1, int arg2, org.apache.http.entity.ContentType arg3) {
        // Байткод инструкций: 67
        // Строковые константы: "Source byte array", "off: ", " len: " и еще 1
        // Вызовы методов: org.apache.http.entity.AbstractHttpEntity.<init>, org.apache.http.util.Args.notNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.entity.ByteArrayEntity.content, org.apache.http.entity.ByteArrayEntity.b, org.apache.http.entity.ByteArrayEntity.off, org.apache.http.entity.ByteArrayEntity.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayEntity(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.entity.ByteArrayEntity.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayEntity(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.entity.ByteArrayEntity.<init>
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
        // Доступ к полям: org.apache.http.entity.ByteArrayEntity.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.io.InputStream getContent() {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.ByteArrayInputStream.<init>
        // Доступ к полям: org.apache.http.entity.ByteArrayEntity.b, org.apache.http.entity.ByteArrayEntity.off, org.apache.http.entity.ByteArrayEntity.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "Output stream"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.io.OutputStream.write, java.io.OutputStream.flush
        // Доступ к полям: org.apache.http.entity.ByteArrayEntity.b, org.apache.http.entity.ByteArrayEntity.off, org.apache.http.entity.ByteArrayEntity.len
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
