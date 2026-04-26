package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/HeaderGroup.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HeaderGroup implements java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 2608834160639271617;
    private final java.util.List headers;

    // ========== МЕТОДЫ ==========

    public HeaderGroup() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.clear
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addHeader(org.apache.http.Header arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeHeader(org.apache.http.Header arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.remove
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateHeader(org.apache.http.Header arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.List.size, java.util.List.get, org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase, java.util.List.set
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHeaders(org.apache.http.Header[] arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.message.HeaderGroup.clear, java.util.Collections.addAll
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.Header getCondensedHeader(java.lang.String arg0) {
        // Байткод инструкций: 58
        // Строковые константы: ", "
        // Вызовы методов: org.apache.http.message.HeaderGroup.getHeaders, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.Header.getValue, org.apache.http.util.CharArrayBuffer.append, java.lang.String.toLowerCase и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header[] getHeaders(java.lang.String arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.size, java.util.List.get, org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header getFirstHeader(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.List.size, java.util.List.get, org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header getLastHeader(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.List.size, java.util.List.get, org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header[] getAllHeaders() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.List.size, java.util.List.toArray
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsHeader(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.List.size, java.util.List.get, org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.HeaderIterator iterator() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.message.BasicListHeaderIterator.<init>
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HeaderIterator iterator(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.message.BasicListHeaderIterator.<init>
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.message.HeaderGroup copy() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.message.HeaderGroup.<init>, java.util.List.addAll
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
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

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: org.apache.http.message.HeaderGroup.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
