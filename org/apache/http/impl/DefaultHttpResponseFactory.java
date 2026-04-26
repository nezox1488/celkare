package org.apache.http.impl;

// Декомпилировано с демаппингом из: org/apache/http/impl/DefaultHttpResponseFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultHttpResponseFactory implements org.apache.http.HttpResponseFactory {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.DefaultHttpResponseFactory INSTANCE;
    protected final org.apache.http.ReasonPhraseCatalog reasonCatalog;

    // ========== МЕТОДЫ ==========

    public DefaultHttpResponseFactory(org.apache.http.ReasonPhraseCatalog arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Reason phrase catalog"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.DefaultHttpResponseFactory.reasonCatalog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpResponseFactory() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.DefaultHttpResponseFactory.<init>
        // Доступ к полям: org.apache.http.impl.EnglishReasonPhraseCatalog.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpResponse newHttpResponse(org.apache.http.ProtocolVersion arg0, int arg1, org.apache.http.protocol.HttpContext arg2) {
        // Байткод инструкций: 29
        // Строковые константы: "HTTP version"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.DefaultHttpResponseFactory.determineLocale, org.apache.http.ReasonPhraseCatalog.getReason, org.apache.http.message.BasicStatusLine.<init>, org.apache.http.message.BasicHttpResponse.<init>
        // Доступ к полям: org.apache.http.impl.DefaultHttpResponseFactory.reasonCatalog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpResponse newHttpResponse(org.apache.http.StatusLine arg0, org.apache.http.protocol.HttpContext arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "Status line"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.DefaultHttpResponseFactory.determineLocale, org.apache.http.message.BasicHttpResponse.<init>
        // Доступ к полям: org.apache.http.impl.DefaultHttpResponseFactory.reasonCatalog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Locale determineLocale(org.apache.http.protocol.HttpContext arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Locale.getDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
