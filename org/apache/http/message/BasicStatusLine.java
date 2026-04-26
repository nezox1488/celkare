package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicStatusLine.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicStatusLine implements org.apache.http.StatusLine, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2443303766890459269;
    private final org.apache.http.ProtocolVersion protoVersion;
    private final int statusCode;
    private final java.lang.String reasonPhrase;

    // ========== МЕТОДЫ ==========

    public BasicStatusLine(org.apache.http.ProtocolVersion arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 17
        // Строковые константы: "Version", "Status code"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.Args.notNegative
        // Доступ к полям: org.apache.http.message.BasicStatusLine.protoVersion, org.apache.http.message.BasicStatusLine.statusCode, org.apache.http.message.BasicStatusLine.reasonPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getStatusCode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicStatusLine.statusCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.ProtocolVersion getProtocolVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicStatusLine.protoVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getReasonPhrase() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicStatusLine.reasonPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.message.BasicLineFormatter.formatStatusLine, org.apache.http.util.CharArrayBuffer.toString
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
