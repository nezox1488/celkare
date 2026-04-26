package org.apache.http.impl.execchain;

// Декомпилировано с демаппингом из: org/apache/http/impl/execchain/ProtocolExec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ProtocolExec implements org.apache.http.impl.execchain.ClientExecChain {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.impl.execchain.ClientExecChain requestExecutor;
    private final org.apache.http.protocol.HttpProcessor httpProcessor;

    // ========== МЕТОДЫ ==========

    public ProtocolExec(org.apache.http.impl.execchain.ClientExecChain arg0, org.apache.http.protocol.HttpProcessor arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "HTTP client request executor", "HTTP protocol processor"
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.execchain.ProtocolExec.log, org.apache.http.impl.execchain.ProtocolExec.requestExecutor, org.apache.http.impl.execchain.ProtocolExec.httpProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void rewriteRequestURI(org.apache.http.client.methods.HttpRequestWrapper arg0, org.apache.http.conn.routing.HttpRoute arg1) throws org.apache.http.ProtocolException {
        // Байткод инструкций: 68
        // Строковые константы: "Invalid URI: "
        // Вызовы методов: org.apache.http.client.methods.HttpRequestWrapper.getURI, org.apache.http.conn.routing.HttpRoute.getProxyHost, org.apache.http.conn.routing.HttpRoute.isTunnelled, java.net.URI.isAbsolute, org.apache.http.conn.routing.HttpRoute.getTargetHost и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.client.methods.CloseableHttpResponse execute(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.client.methods.HttpRequestWrapper arg1, org.apache.http.client.protocol.HttpClientContext arg2, org.apache.http.client.methods.HttpExecutionAware arg3) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 233
        // Строковые константы: "HTTP route", "HTTP request", "HTTP context" и еще 9
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.methods.HttpRequestWrapper.getOriginal, org.apache.http.client.methods.HttpUriRequest.getURI, org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getUri и другие...
        // Доступ к полям: org.apache.http.impl.execchain.ProtocolExec.log, org.apache.http.impl.execchain.ProtocolExec.httpProcessor, org.apache.http.impl.execchain.ProtocolExec.requestExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
