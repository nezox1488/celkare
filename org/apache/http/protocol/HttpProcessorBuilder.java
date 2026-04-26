package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/HttpProcessorBuilder.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpProcessorBuilder {

    // ========== ПОЛЯ ==========
    private org.apache.http.protocol.ChainBuilder requestChainBuilder;
    private org.apache.http.protocol.ChainBuilder responseChainBuilder;

    // ========== МЕТОДЫ ==========

    public static org.apache.http.protocol.HttpProcessorBuilder create() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.HttpProcessorBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    HttpProcessorBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.http.protocol.ChainBuilder getRequestChainBuilder() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.protocol.ChainBuilder.<init>
        // Доступ к полям: org.apache.http.protocol.HttpProcessorBuilder.requestChainBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.http.protocol.ChainBuilder getResponseChainBuilder() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.protocol.ChainBuilder.<init>
        // Доступ к полям: org.apache.http.protocol.HttpProcessorBuilder.responseChainBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpProcessorBuilder addFirst(org.apache.http.HttpRequestInterceptor arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.protocol.HttpProcessorBuilder.getRequestChainBuilder, org.apache.http.protocol.ChainBuilder.addFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpProcessorBuilder addLast(org.apache.http.HttpRequestInterceptor arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.protocol.HttpProcessorBuilder.getRequestChainBuilder, org.apache.http.protocol.ChainBuilder.addLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpProcessorBuilder add(org.apache.http.HttpRequestInterceptor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.HttpProcessorBuilder.addLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpProcessorBuilder addAllFirst(org.apache.http.HttpRequestInterceptor[] arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.protocol.HttpProcessorBuilder.getRequestChainBuilder, org.apache.http.protocol.ChainBuilder.addAllFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpProcessorBuilder addAllLast(org.apache.http.HttpRequestInterceptor[] arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.protocol.HttpProcessorBuilder.getRequestChainBuilder, org.apache.http.protocol.ChainBuilder.addAllLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpProcessorBuilder addAll(org.apache.http.HttpRequestInterceptor[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.HttpProcessorBuilder.addAllLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpProcessorBuilder addFirst(org.apache.http.HttpResponseInterceptor arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.protocol.HttpProcessorBuilder.getResponseChainBuilder, org.apache.http.protocol.ChainBuilder.addFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpProcessorBuilder addLast(org.apache.http.HttpResponseInterceptor arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.protocol.HttpProcessorBuilder.getResponseChainBuilder, org.apache.http.protocol.ChainBuilder.addLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpProcessorBuilder add(org.apache.http.HttpResponseInterceptor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.HttpProcessorBuilder.addLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpProcessorBuilder addAllFirst(org.apache.http.HttpResponseInterceptor[] arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.protocol.HttpProcessorBuilder.getResponseChainBuilder, org.apache.http.protocol.ChainBuilder.addAllFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpProcessorBuilder addAllLast(org.apache.http.HttpResponseInterceptor[] arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.protocol.HttpProcessorBuilder.getResponseChainBuilder, org.apache.http.protocol.ChainBuilder.addAllLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpProcessorBuilder addAll(org.apache.http.HttpResponseInterceptor[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.HttpProcessorBuilder.addAllLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.protocol.HttpProcessor build() {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.protocol.ChainBuilder.build, org.apache.http.protocol.ImmutableHttpProcessor.<init>
        // Доступ к полям: org.apache.http.protocol.HttpProcessorBuilder.requestChainBuilder, org.apache.http.protocol.HttpProcessorBuilder.responseChainBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
