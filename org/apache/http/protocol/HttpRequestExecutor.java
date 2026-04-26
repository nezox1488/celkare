package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/HttpRequestExecutor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpRequestExecutor {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_WAIT_FOR_CONTINUE = 3000;
    private final int waitForContinue;

    // ========== МЕТОДЫ ==========

    public HttpRequestExecutor(int arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "Wait for continue time"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.positive
        // Доступ к полям: org.apache.http.protocol.HttpRequestExecutor.waitForContinue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpRequestExecutor() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.protocol.HttpRequestExecutor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean canResponseHaveBody(org.apache.http.HttpRequest arg0, org.apache.http.HttpResponse arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "HEAD"
        // Вызовы методов: org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getMethod, java.lang.String.equalsIgnoreCase, org.apache.http.HttpResponse.getStatusLine, org.apache.http.StatusLine.getStatusCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.HttpResponse execute(org.apache.http.HttpRequest arg0, org.apache.http.HttpClientConnection arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 49
        // Строковые константы: "HTTP request", "Client connection", "HTTP context"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.protocol.HttpRequestExecutor.doSendRequest, org.apache.http.protocol.HttpRequestExecutor.doReceiveResponse, org.apache.http.protocol.HttpRequestExecutor.closeConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void closeConnection(org.apache.http.HttpClientConnection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.HttpClientConnection.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void preProcess(org.apache.http.HttpRequest arg0, org.apache.http.protocol.HttpProcessor arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 21
        // Строковые константы: "HTTP request", "HTTP processor", "HTTP context" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.protocol.HttpContext.setAttribute, org.apache.http.protocol.HttpProcessor.process
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.HttpResponse doSendRequest(org.apache.http.HttpRequest arg0, org.apache.http.HttpClientConnection arg1, org.apache.http.protocol.HttpContext arg2) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 107
        // Строковые константы: "HTTP request", "Client connection", "HTTP context" и еще 4
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.protocol.HttpContext.setAttribute, org.apache.http.HttpClientConnection.sendRequestHeader, org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getProtocolVersion и другие...
        // Доступ к полям: java.lang.Boolean.FALSE, org.apache.http.HttpVersion.HTTP_1_0, org.apache.http.protocol.HttpRequestExecutor.waitForContinue, java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.HttpResponse doReceiveResponse(org.apache.http.HttpRequest arg0, org.apache.http.HttpClientConnection arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 43
        // Строковые константы: "HTTP request", "Client connection", "HTTP context"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpClientConnection.receiveResponseHeader, org.apache.http.protocol.HttpRequestExecutor.canResponseHaveBody, org.apache.http.HttpClientConnection.receiveResponseEntity, org.apache.http.HttpResponse.getStatusLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void postProcess(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpProcessor arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 21
        // Строковые константы: "HTTP response", "HTTP processor", "HTTP context" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.protocol.HttpContext.setAttribute, org.apache.http.protocol.HttpProcessor.process
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
