package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/ImmutableHttpProcessor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class ImmutableHttpProcessor implements org.apache.http.protocol.HttpProcessor {

    // ========== ПОЛЯ ==========
    private final org.apache.http.HttpRequestInterceptor[] requestInterceptors;
    private final org.apache.http.HttpResponseInterceptor[] responseInterceptors;

    // ========== МЕТОДЫ ==========

    public ImmutableHttpProcessor(org.apache.http.HttpRequestInterceptor[] arg0, org.apache.http.HttpResponseInterceptor[] arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Object.<init>, java.lang.System.arraycopy
        // Доступ к полям: org.apache.http.protocol.ImmutableHttpProcessor.requestInterceptors, org.apache.http.protocol.ImmutableHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImmutableHttpProcessor(java.util.List arg0, java.util.List arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.<init>, java.util.List.size, java.util.List.toArray
        // Доступ к полям: org.apache.http.protocol.ImmutableHttpProcessor.requestInterceptors, org.apache.http.protocol.ImmutableHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImmutableHttpProcessor(org.apache.http.protocol.HttpRequestInterceptorList arg0, org.apache.http.protocol.HttpResponseInterceptorList arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.protocol.HttpRequestInterceptorList.getRequestInterceptorCount, org.apache.http.protocol.HttpRequestInterceptorList.getRequestInterceptor, org.apache.http.protocol.HttpResponseInterceptorList.getResponseInterceptorCount, org.apache.http.protocol.HttpResponseInterceptorList.getResponseInterceptor и другие...
        // Доступ к полям: org.apache.http.protocol.ImmutableHttpProcessor.requestInterceptors, org.apache.http.protocol.ImmutableHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImmutableHttpProcessor(org.apache.http.HttpRequestInterceptor[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.protocol.ImmutableHttpProcessor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImmutableHttpProcessor(org.apache.http.HttpResponseInterceptor[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.protocol.ImmutableHttpProcessor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpRequest arg0, org.apache.http.protocol.HttpContext arg1) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.HttpRequestInterceptor.process
        // Доступ к полям: org.apache.http.protocol.ImmutableHttpProcessor.requestInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.HttpResponseInterceptor.process
        // Доступ к полям: org.apache.http.protocol.ImmutableHttpProcessor.responseInterceptors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
