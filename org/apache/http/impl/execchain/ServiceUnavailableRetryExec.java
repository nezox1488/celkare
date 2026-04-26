package org.apache.http.impl.execchain;

// Декомпилировано с демаппингом из: org/apache/http/impl/execchain/ServiceUnavailableRetryExec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ServiceUnavailableRetryExec implements org.apache.http.impl.execchain.ClientExecChain {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.impl.execchain.ClientExecChain requestExecutor;
    private final org.apache.http.client.ServiceUnavailableRetryStrategy retryStrategy;

    // ========== МЕТОДЫ ==========

    public ServiceUnavailableRetryExec(org.apache.http.impl.execchain.ClientExecChain arg0, org.apache.http.client.ServiceUnavailableRetryStrategy arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "HTTP request executor", "Retry strategy"
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.execchain.ServiceUnavailableRetryExec.log, org.apache.http.impl.execchain.ServiceUnavailableRetryExec.requestExecutor, org.apache.http.impl.execchain.ServiceUnavailableRetryExec.retryStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.client.methods.CloseableHttpResponse execute(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.client.methods.HttpRequestWrapper arg1, org.apache.http.client.protocol.HttpClientContext arg2, org.apache.http.client.methods.HttpExecutionAware arg3) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 76
        // Строковые константы: "Wait for "
        // Вызовы методов: org.apache.http.client.methods.HttpRequestWrapper.getAllHeaders, org.apache.http.impl.execchain.ClientExecChain.execute, org.apache.http.client.ServiceUnavailableRetryStrategy.retryRequest, org.apache.http.client.methods.CloseableHttpResponse.close, org.apache.http.client.ServiceUnavailableRetryStrategy.getRetryInterval и другие...
        // Доступ к полям: org.apache.http.impl.execchain.ServiceUnavailableRetryExec.requestExecutor, org.apache.http.impl.execchain.ServiceUnavailableRetryExec.retryStrategy, org.apache.http.impl.execchain.ServiceUnavailableRetryExec.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
