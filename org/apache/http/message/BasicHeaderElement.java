package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicHeaderElement.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicHeaderElement implements org.apache.http.HeaderElement, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final java.lang.String value;
    private final org.apache.http.NameValuePair[] parameters;

    // ========== МЕТОДЫ ==========

    public BasicHeaderElement(java.lang.String arg0, java.lang.String arg1, org.apache.http.NameValuePair[] arg2) {
        // Байткод инструкций: 24
        // Строковые константы: "Name"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.message.BasicHeaderElement.name, org.apache.http.message.BasicHeaderElement.value, org.apache.http.message.BasicHeaderElement.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicHeaderElement(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.message.BasicHeaderElement.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicHeaderElement.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicHeaderElement.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.NameValuePair[] getParameters() {
        // Байткод инструкций: 5
        // Вызовы методов: [Lorg.apache.http.NameValuePair;.clone
        // Доступ к полям: org.apache.http.message.BasicHeaderElement.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getParameterCount() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.message.BasicHeaderElement.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.NameValuePair getParameter(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.message.BasicHeaderElement.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.NameValuePair getParameterByName(java.lang.String arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Name"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.NameValuePair.getName, java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.http.message.BasicHeaderElement.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.String.equals, org.apache.http.util.LangUtils.equals
        // Доступ к полям: org.apache.http.message.BasicHeaderElement.name, org.apache.http.message.BasicHeaderElement.value, org.apache.http.message.BasicHeaderElement.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.http.util.LangUtils.hashCode
        // Доступ к полям: org.apache.http.message.BasicHeaderElement.name, org.apache.http.message.BasicHeaderElement.value, org.apache.http.message.BasicHeaderElement.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 52
        // Строковые константы: "=", "; "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.message.BasicHeaderElement.name, org.apache.http.message.BasicHeaderElement.value, org.apache.http.message.BasicHeaderElement.parameters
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
