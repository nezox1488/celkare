package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicRequestLine.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicRequestLine implements org.apache.http.RequestLine, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 2810581718468737193;
    private final org.apache.http.ProtocolVersion protoversion;
    private final java.lang.String method;
    private final java.lang.String uri;

    // ========== МЕТОДЫ ==========

    public BasicRequestLine(java.lang.String arg0, java.lang.String arg1, org.apache.http.ProtocolVersion arg2) {
        // Байткод инструкций: 21
        // Строковые константы: "Method", "URI", "Version"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.message.BasicRequestLine.method, org.apache.http.message.BasicRequestLine.uri, org.apache.http.message.BasicRequestLine.protoversion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getMethod() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicRequestLine.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.ProtocolVersion getProtocolVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicRequestLine.protoversion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUri() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicRequestLine.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.message.BasicLineFormatter.formatRequestLine, org.apache.http.util.CharArrayBuffer.toString
        // Доступ к полям: org.apache.http.message.BasicLineFormatter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
