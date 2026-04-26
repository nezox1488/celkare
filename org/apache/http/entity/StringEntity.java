package org.apache.http.entity;

// Декомпилировано с демаппингом из: org/apache/http/entity/StringEntity.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class StringEntity extends org.apache.http.entity.AbstractHttpEntity implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected final byte[] content;

    // ========== МЕТОДЫ ==========

    public StringEntity(java.lang.String arg0, org.apache.http.entity.ContentType arg1) throws java.nio.charset.UnsupportedCharsetException {
        // Байткод инструкций: 45
        // Строковые константы: "Source string"
        // Вызовы методов: org.apache.http.entity.AbstractHttpEntity.<init>, org.apache.http.util.Args.notNull, org.apache.http.entity.ContentType.getCharset, java.nio.charset.Charset.name, java.lang.String.getBytes
        // Доступ к полям: org.apache.http.protocol.HTTP.DEF_CONTENT_CHARSET, org.apache.http.entity.StringEntity.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringEntity(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) throws java.io.UnsupportedEncodingException {
        // Байткод инструкций: 40
        // Строковые константы: "Source string", "text/plain", "ISO-8859-1" и еще 1
        // Вызовы методов: org.apache.http.entity.AbstractHttpEntity.<init>, org.apache.http.util.Args.notNull, java.lang.String.getBytes, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.http.entity.StringEntity.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringEntity(java.lang.String arg0, java.lang.String arg1) throws java.nio.charset.UnsupportedCharsetException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.entity.ContentType.getMimeType, org.apache.http.entity.ContentType.create, org.apache.http.entity.StringEntity.<init>
        // Доступ к полям: org.apache.http.entity.ContentType.TEXT_PLAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringEntity(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.entity.ContentType.getMimeType, org.apache.http.entity.ContentType.create, org.apache.http.entity.StringEntity.<init>
        // Доступ к полям: org.apache.http.entity.ContentType.TEXT_PLAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringEntity(java.lang.String arg0) throws java.io.UnsupportedEncodingException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.entity.StringEntity.<init>
        // Доступ к полям: org.apache.http.entity.ContentType.DEFAULT_TEXT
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
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.entity.StringEntity.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.io.InputStream getContent() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.ByteArrayInputStream.<init>
        // Доступ к полям: org.apache.http.entity.StringEntity.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Строковые константы: "Output stream"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.io.OutputStream.write, java.io.OutputStream.flush
        // Доступ к полям: org.apache.http.entity.StringEntity.content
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
