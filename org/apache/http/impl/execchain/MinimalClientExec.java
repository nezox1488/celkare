package org.apache.http.impl.execchain;

// Декомпилировано с демаппингом из: org/apache/http/impl/execchain/MinimalClientExec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class MinimalClientExec implements org.apache.http.impl.execchain.ClientExecChain {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.protocol.HttpRequestExecutor requestExecutor;
    private final org.apache.http.conn.HttpClientConnectionManager connManager;
    private final org.apache.http.ConnectionReuseStrategy reuseStrategy;
    private final org.apache.http.conn.ConnectionKeepAliveStrategy keepAliveStrategy;
    private final org.apache.http.protocol.HttpProcessor httpProcessor;

    // ========== МЕТОДЫ ==========

    public MinimalClientExec(org.apache.http.protocol.HttpRequestExecutor arg0, org.apache.http.conn.HttpClientConnectionManager arg1, org.apache.http.ConnectionReuseStrategy arg2, org.apache.http.conn.ConnectionKeepAliveStrategy arg3) {
        // Байткод инструкций: 72
        // Строковые константы: "HTTP request executor", "Client connection manager", "Connection reuse strategy" и еще 3
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull, org.apache.http.protocol.RequestContent.<init> и другие...
        // Доступ к полям: org.apache.http.impl.execchain.MinimalClientExec.log, org.apache.http.impl.execchain.MinimalClientExec.httpProcessor, org.apache.http.impl.execchain.MinimalClientExec.requestExecutor, org.apache.http.impl.execchain.MinimalClientExec.connManager, org.apache.http.impl.execchain.MinimalClientExec.reuseStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void rewriteRequestURI(org.apache.http.client.methods.HttpRequestWrapper arg0, org.apache.http.conn.routing.HttpRoute arg1) throws org.apache.http.ProtocolException {
        // Байткод инструкций: 44
        // Строковые константы: "Invalid URI: "
        // Вызовы методов: org.apache.http.client.methods.HttpRequestWrapper.getURI, java.net.URI.isAbsolute, org.apache.http.client.utils.URIUtils.rewriteURI, org.apache.http.client.methods.HttpRequestWrapper.setURI, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.client.methods.CloseableHttpResponse execute(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.client.methods.HttpRequestWrapper arg1, org.apache.http.client.protocol.HttpClientContext arg2, org.apache.http.client.methods.HttpExecutionAware arg3) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 290
        // Строковые константы: "HTTP route", "HTTP request", "HTTP context" и еще 9
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.execchain.MinimalClientExec.rewriteRequestURI, org.apache.http.conn.HttpClientConnectionManager.requestConnection, org.apache.http.client.methods.HttpExecutionAware.isAborted, org.apache.http.conn.ConnectionRequest.cancel и другие...
        // Доступ к полям: org.apache.http.impl.execchain.MinimalClientExec.connManager, java.util.concurrent.TimeUnit.MILLISECONDS, org.apache.http.impl.execchain.MinimalClientExec.log, org.apache.http.impl.execchain.MinimalClientExec.httpProcessor, org.apache.http.impl.execchain.MinimalClientExec.requestExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
