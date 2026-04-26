package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BufferedHeader.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BufferedHeader implements org.apache.http.FormattedHeader, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2768352615787625448;
    private final java.lang.String name;
    private final org.apache.http.util.CharArrayBuffer buffer;
    private final int valuePos;

    // ========== МЕТОДЫ ==========

    public BufferedHeader(org.apache.http.util.CharArrayBuffer arg0) throws org.apache.http.ParseException {
        // Байткод инструкций: 61
        // Строковые константы: "Char array buffer", "Invalid header: ", "Invalid header: "
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.CharArrayBuffer.indexOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.message.BufferedHeader.buffer, org.apache.http.message.BufferedHeader.name, org.apache.http.message.BufferedHeader.valuePos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BufferedHeader.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.length, org.apache.http.util.CharArrayBuffer.substringTrimmed
        // Доступ к полям: org.apache.http.message.BufferedHeader.buffer, org.apache.http.message.BufferedHeader.valuePos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HeaderElement[] getElements() throws org.apache.http.ParseException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.length, org.apache.http.message.ParserCursor.<init>, org.apache.http.message.ParserCursor.updatePos, org.apache.http.message.BasicHeaderValueParser.parseElements
        // Доступ к полям: org.apache.http.message.BufferedHeader.buffer, org.apache.http.message.BufferedHeader.valuePos, org.apache.http.message.BasicHeaderValueParser.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getValuePos() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BufferedHeader.valuePos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.util.CharArrayBuffer getBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BufferedHeader.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.toString
        // Доступ к полям: org.apache.http.message.BufferedHeader.buffer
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
