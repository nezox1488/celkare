package org.apache.http.impl.execchain;

// Декомпилировано с демаппингом из: org/apache/http/impl/execchain/RetryExec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RetryExec implements org.apache.http.impl.execchain.ClientExecChain {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.impl.execchain.ClientExecChain requestExecutor;
    private final org.apache.http.client.HttpRequestRetryHandler retryHandler;

    // ========== МЕТОДЫ ==========

    public RetryExec(org.apache.http.impl.execchain.ClientExecChain arg0, org.apache.http.client.HttpRequestRetryHandler arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "HTTP request executor", "HTTP request retry handler"
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.execchain.RetryExec.log, org.apache.http.impl.execchain.RetryExec.requestExecutor, org.apache.http.impl.execchain.RetryExec.retryHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.client.methods.CloseableHttpResponse execute(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.client.methods.HttpRequestWrapper arg1, org.apache.http.client.protocol.HttpClientContext arg2, org.apache.http.client.methods.HttpExecutionAware arg3) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 149
        // Строковые константы: "HTTP route", "HTTP request", "HTTP context" и еще 8
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.methods.HttpRequestWrapper.getAllHeaders, org.apache.http.impl.execchain.ClientExecChain.execute, org.apache.http.client.methods.HttpExecutionAware.isAborted, org.apache.commons.logging.Log.debug и другие...
        // Доступ к полям: org.apache.http.impl.execchain.RetryExec.requestExecutor, org.apache.http.impl.execchain.RetryExec.log, org.apache.http.impl.execchain.RetryExec.retryHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
