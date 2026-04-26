package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicHttpResponse.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicHttpResponse extends org.apache.http.message.AbstractHttpMessage implements org.apache.http.HttpResponse {

    // ========== ПОЛЯ ==========
    private org.apache.http.StatusLine statusline;
    private org.apache.http.ProtocolVersion ver;
    private int code;
    private java.lang.String reasonPhrase;
    private org.apache.http.HttpEntity entity;
    private final org.apache.http.ReasonPhraseCatalog reasonCatalog;
    private java.util.Locale locale;

    // ========== МЕТОДЫ ==========

    public BasicHttpResponse(org.apache.http.StatusLine arg0, org.apache.http.ReasonPhraseCatalog arg1, java.util.Locale arg2) {
        // Байткод инструкций: 27
        // Строковые константы: "Status line"
        // Вызовы методов: org.apache.http.message.AbstractHttpMessage.<init>, org.apache.http.util.Args.notNull, org.apache.http.StatusLine.getProtocolVersion, org.apache.http.StatusLine.getStatusCode, org.apache.http.StatusLine.getReasonPhrase
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.statusline, org.apache.http.message.BasicHttpResponse.ver, org.apache.http.message.BasicHttpResponse.code, org.apache.http.message.BasicHttpResponse.reasonPhrase, org.apache.http.message.BasicHttpResponse.reasonCatalog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicHttpResponse(org.apache.http.StatusLine arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Status line"
        // Вызовы методов: org.apache.http.message.AbstractHttpMessage.<init>, org.apache.http.util.Args.notNull, org.apache.http.StatusLine.getProtocolVersion, org.apache.http.StatusLine.getStatusCode, org.apache.http.StatusLine.getReasonPhrase
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.statusline, org.apache.http.message.BasicHttpResponse.ver, org.apache.http.message.BasicHttpResponse.code, org.apache.http.message.BasicHttpResponse.reasonPhrase, org.apache.http.message.BasicHttpResponse.reasonCatalog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicHttpResponse(org.apache.http.ProtocolVersion arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "Status code"
        // Вызовы методов: org.apache.http.message.AbstractHttpMessage.<init>, org.apache.http.util.Args.notNegative
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.statusline, org.apache.http.message.BasicHttpResponse.ver, org.apache.http.message.BasicHttpResponse.code, org.apache.http.message.BasicHttpResponse.reasonPhrase, org.apache.http.message.BasicHttpResponse.reasonCatalog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.ProtocolVersion getProtocolVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.ver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.StatusLine getStatusLine() {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.http.message.BasicHttpResponse.getReason, org.apache.http.message.BasicStatusLine.<init>
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.statusline, org.apache.http.message.BasicHttpResponse.ver, org.apache.http.HttpVersion.HTTP_1_1, org.apache.http.message.BasicHttpResponse.code, org.apache.http.message.BasicHttpResponse.reasonPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpEntity getEntity() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Locale getLocale() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setStatusLine(org.apache.http.StatusLine arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Status line"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.StatusLine.getProtocolVersion, org.apache.http.StatusLine.getStatusCode, org.apache.http.StatusLine.getReasonPhrase
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.statusline, org.apache.http.message.BasicHttpResponse.ver, org.apache.http.message.BasicHttpResponse.code, org.apache.http.message.BasicHttpResponse.reasonPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStatusLine(org.apache.http.ProtocolVersion arg0, int arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "Status code"
        // Вызовы методов: org.apache.http.util.Args.notNegative
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.statusline, org.apache.http.message.BasicHttpResponse.ver, org.apache.http.message.BasicHttpResponse.code, org.apache.http.message.BasicHttpResponse.reasonPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStatusLine(org.apache.http.ProtocolVersion arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 17
        // Строковые константы: "Status code"
        // Вызовы методов: org.apache.http.util.Args.notNegative
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.statusline, org.apache.http.message.BasicHttpResponse.ver, org.apache.http.message.BasicHttpResponse.code, org.apache.http.message.BasicHttpResponse.reasonPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStatusCode(int arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Status code"
        // Вызовы методов: org.apache.http.util.Args.notNegative
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.statusline, org.apache.http.message.BasicHttpResponse.code, org.apache.http.message.BasicHttpResponse.reasonPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setReasonPhrase(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.statusline, org.apache.http.message.BasicHttpResponse.reasonPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEntity(org.apache.http.HttpEntity arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLocale(java.util.Locale arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "Locale"
        // Вызовы методов: org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.locale, org.apache.http.message.BasicHttpResponse.statusline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String getReason(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Locale.getDefault, org.apache.http.ReasonPhraseCatalog.getReason
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.reasonCatalog, org.apache.http.message.BasicHttpResponse.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: " "
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.http.message.BasicHttpResponse.getStatusLine, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.message.BasicHttpResponse.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
