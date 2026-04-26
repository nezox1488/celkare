package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/AbstractHttpMessage.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractHttpMessage implements org.apache.http.HttpMessage {

    // ========== ПОЛЯ ==========
    protected org.apache.http.message.HeaderGroup headergroup;
    protected org.apache.http.params.HttpParams params;

    // ========== МЕТОДЫ ==========

    protected AbstractHttpMessage(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.message.HeaderGroup.<init>
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup, org.apache.http.message.AbstractHttpMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractHttpMessage() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.message.AbstractHttpMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsHeader(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.message.HeaderGroup.containsHeader
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.Header[] getHeaders(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.message.HeaderGroup.getHeaders
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header getFirstHeader(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.message.HeaderGroup.getFirstHeader
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header getLastHeader(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.message.HeaderGroup.getLastHeader
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header[] getAllHeaders() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.message.HeaderGroup.getAllHeaders
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addHeader(org.apache.http.Header arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.message.HeaderGroup.addHeader
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addHeader(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "Header name"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.BasicHeader.<init>, org.apache.http.message.HeaderGroup.addHeader
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHeader(org.apache.http.Header arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.message.HeaderGroup.updateHeader
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHeader(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "Header name"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.BasicHeader.<init>, org.apache.http.message.HeaderGroup.updateHeader
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHeaders(org.apache.http.Header[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.message.HeaderGroup.setHeaders
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeHeader(org.apache.http.Header arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.message.HeaderGroup.removeHeader
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeHeaders(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.http.message.HeaderGroup.iterator, org.apache.http.HeaderIterator.hasNext, org.apache.http.HeaderIterator.nextHeader, org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HeaderIterator headerIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.message.HeaderGroup.iterator
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HeaderIterator headerIterator(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.message.HeaderGroup.iterator
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.params.HttpParams getParams() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.params.BasicHttpParams.<init>
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setParams(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "HTTP parameters"
        // Вызовы методов: org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.message.AbstractHttpMessage.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
