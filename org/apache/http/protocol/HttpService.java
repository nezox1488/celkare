package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/HttpService.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpService {

    // ========== ПОЛЯ ==========
    private volatile org.apache.http.params.HttpParams params;
    private volatile org.apache.http.protocol.HttpProcessor processor;
    private volatile org.apache.http.protocol.HttpRequestHandlerMapper handlerMapper;
    private volatile org.apache.http.ConnectionReuseStrategy connStrategy;
    private volatile org.apache.http.HttpResponseFactory responseFactory;
    private volatile org.apache.http.protocol.HttpExpectationVerifier expectationVerifier;

    // ========== МЕТОДЫ ==========

    public HttpService(org.apache.http.protocol.HttpProcessor arg0, org.apache.http.ConnectionReuseStrategy arg1, org.apache.http.HttpResponseFactory arg2, org.apache.http.protocol.HttpRequestHandlerResolver arg3, org.apache.http.protocol.HttpExpectationVerifier arg4, org.apache.http.params.HttpParams arg5) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.protocol.HttpService$HttpRequestHandlerResolverAdapter.<init>, org.apache.http.protocol.HttpService.<init>
        // Доступ к полям: org.apache.http.protocol.HttpService.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpService(org.apache.http.protocol.HttpProcessor arg0, org.apache.http.ConnectionReuseStrategy arg1, org.apache.http.HttpResponseFactory arg2, org.apache.http.protocol.HttpRequestHandlerResolver arg3, org.apache.http.params.HttpParams arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.protocol.HttpService$HttpRequestHandlerResolverAdapter.<init>, org.apache.http.protocol.HttpService.<init>
        // Доступ к полям: org.apache.http.protocol.HttpService.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpService(org.apache.http.protocol.HttpProcessor arg0, org.apache.http.ConnectionReuseStrategy arg1, org.apache.http.HttpResponseFactory arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.protocol.HttpService.setHttpProcessor, org.apache.http.protocol.HttpService.setConnReuseStrategy, org.apache.http.protocol.HttpService.setResponseFactory
        // Доступ к полям: org.apache.http.protocol.HttpService.params, org.apache.http.protocol.HttpService.processor, org.apache.http.protocol.HttpService.handlerMapper, org.apache.http.protocol.HttpService.connStrategy, org.apache.http.protocol.HttpService.responseFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpService(org.apache.http.protocol.HttpProcessor arg0, org.apache.http.ConnectionReuseStrategy arg1, org.apache.http.HttpResponseFactory arg2, org.apache.http.protocol.HttpRequestHandlerMapper arg3, org.apache.http.protocol.HttpExpectationVerifier arg4) {
        // Байткод инструкций: 51
        // Строковые константы: "HTTP processor"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull и другие...
        // Доступ к полям: org.apache.http.protocol.HttpService.params, org.apache.http.protocol.HttpService.processor, org.apache.http.protocol.HttpService.handlerMapper, org.apache.http.protocol.HttpService.connStrategy, org.apache.http.protocol.HttpService.responseFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpService(org.apache.http.protocol.HttpProcessor arg0, org.apache.http.ConnectionReuseStrategy arg1, org.apache.http.HttpResponseFactory arg2, org.apache.http.protocol.HttpRequestHandlerMapper arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.protocol.HttpService.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpService(org.apache.http.protocol.HttpProcessor arg0, org.apache.http.protocol.HttpRequestHandlerMapper arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.protocol.HttpService.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHttpProcessor(org.apache.http.protocol.HttpProcessor arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "HTTP processor"
        // Вызовы методов: org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.protocol.HttpService.processor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setConnReuseStrategy(org.apache.http.ConnectionReuseStrategy arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "Connection reuse strategy"
        // Вызовы методов: org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.protocol.HttpService.connStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setResponseFactory(org.apache.http.HttpResponseFactory arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "Response factory"
        // Вызовы методов: org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.protocol.HttpService.responseFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setParams(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.protocol.HttpService.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHandlerResolver(org.apache.http.protocol.HttpRequestHandlerResolver arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.protocol.HttpService$HttpRequestHandlerResolverAdapter.<init>
        // Доступ к полям: org.apache.http.protocol.HttpService.handlerMapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setExpectationVerifier(org.apache.http.protocol.HttpExpectationVerifier arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.protocol.HttpService.expectationVerifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.params.HttpParams getParams() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.protocol.HttpService.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void handleRequest(org.apache.http.HttpServerConnection arg0, org.apache.http.protocol.HttpContext arg1) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 149
        // Строковые константы: "http.connection", "http.request", "http.response"
        // Вызовы методов: org.apache.http.protocol.HttpContext.setAttribute, org.apache.http.HttpServerConnection.receiveRequestHeader, org.apache.http.HttpEntityEnclosingRequest.expectContinue, org.apache.http.HttpResponseFactory.newHttpResponse, org.apache.http.protocol.HttpExpectationVerifier.verify и другие...
        // Доступ к полям: org.apache.http.protocol.HttpService.responseFactory, org.apache.http.HttpVersion.HTTP_1_1, org.apache.http.protocol.HttpService.expectationVerifier, org.apache.http.HttpVersion.HTTP_1_0, org.apache.http.protocol.HttpService.processor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleException(org.apache.http.HttpException arg0, org.apache.http.HttpResponse arg1) {
        // Байткод инструкций: 52
        // Строковые константы: "text/plain; charset=US-ASCII"
        // Вызовы методов: org.apache.http.HttpResponse.setStatusCode, org.apache.http.HttpException.getMessage, org.apache.http.HttpException.toString, org.apache.http.util.EncodingUtils.getAsciiBytes, org.apache.http.entity.ByteArrayEntity.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doService(org.apache.http.HttpRequest arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.http.protocol.HttpRequestHandlerMapper.lookup, org.apache.http.protocol.HttpRequestHandler.handle, org.apache.http.HttpResponse.setStatusCode
        // Доступ к полям: org.apache.http.protocol.HttpService.handlerMapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
