package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicHeader.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicHeader implements org.apache.http.Header, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -5427236326487562174;
    private final java.lang.String name;
    private final java.lang.String value;

    // ========== МЕТОДЫ ==========

    public BasicHeader(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "Name"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.message.BasicHeader.name, org.apache.http.message.BasicHeader.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicHeader.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicHeader.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.message.BasicLineFormatter.formatHeader, org.apache.http.util.CharArrayBuffer.toString
        // Доступ к полям: org.apache.http.message.BasicLineFormatter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HeaderElement[] getElements() throws org.apache.http.ParseException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.message.BasicHeaderValueParser.parseElements
        // Доступ к полям: org.apache.http.message.BasicHeader.value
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
