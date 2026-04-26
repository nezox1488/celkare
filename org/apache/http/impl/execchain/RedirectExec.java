package org.apache.http.impl.execchain;

// Декомпилировано с демаппингом из: org/apache/http/impl/execchain/RedirectExec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RedirectExec implements org.apache.http.impl.execchain.ClientExecChain {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.impl.execchain.ClientExecChain requestExecutor;
    private final org.apache.http.client.RedirectStrategy redirectStrategy;
    private final org.apache.http.conn.routing.HttpRoutePlanner routePlanner;

    // ========== МЕТОДЫ ==========

    public RedirectExec(org.apache.http.impl.execchain.ClientExecChain arg0, org.apache.http.conn.routing.HttpRoutePlanner arg1, org.apache.http.client.RedirectStrategy arg2) {
        // Байткод инструкций: 29
        // Строковые константы: "HTTP client request executor", "HTTP route planner", "HTTP redirect strategy"
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.execchain.RedirectExec.log, org.apache.http.impl.execchain.RedirectExec.requestExecutor, org.apache.http.impl.execchain.RedirectExec.routePlanner, org.apache.http.impl.execchain.RedirectExec.redirectStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.client.methods.CloseableHttpResponse execute(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.client.methods.HttpRequestWrapper arg1, org.apache.http.client.protocol.HttpClientContext arg2, org.apache.http.client.methods.HttpExecutionAware arg3) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 249
        // Строковые константы: "HTTP route", "HTTP request", "HTTP context" и еще 8
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.protocol.HttpClientContext.getRedirectLocations, java.util.List.clear, org.apache.http.client.protocol.HttpClientContext.getRequestConfig, org.apache.http.client.config.RequestConfig.getMaxRedirects и другие...
        // Доступ к полям: org.apache.http.impl.execchain.RedirectExec.requestExecutor, org.apache.http.impl.execchain.RedirectExec.redirectStrategy, org.apache.http.impl.execchain.RedirectExec.log, org.apache.http.impl.execchain.RedirectExec.routePlanner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
