package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicNameValuePair.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicNameValuePair implements org.apache.http.NameValuePair, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6437800749411518984;
    private final java.lang.String name;
    private final java.lang.String value;

    // ========== МЕТОДЫ ==========

    public BasicNameValuePair(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "Name"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.message.BasicNameValuePair.name, org.apache.http.message.BasicNameValuePair.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicNameValuePair.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicNameValuePair.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 39
        // Строковые константы: "="
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.message.BasicNameValuePair.value, org.apache.http.message.BasicNameValuePair.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.String.equals, org.apache.http.util.LangUtils.equals
        // Доступ к полям: org.apache.http.message.BasicNameValuePair.name, org.apache.http.message.BasicNameValuePair.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.util.LangUtils.hashCode
        // Доступ к полям: org.apache.http.message.BasicNameValuePair.name, org.apache.http.message.BasicNameValuePair.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
