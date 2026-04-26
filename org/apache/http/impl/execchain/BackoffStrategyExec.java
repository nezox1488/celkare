package org.apache.http.impl.execchain;

// Декомпилировано с демаппингом из: org/apache/http/impl/execchain/BackoffStrategyExec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BackoffStrategyExec implements org.apache.http.impl.execchain.ClientExecChain {

    // ========== ПОЛЯ ==========
    private final org.apache.http.impl.execchain.ClientExecChain requestExecutor;
    private final org.apache.http.client.ConnectionBackoffStrategy connectionBackoffStrategy;
    private final org.apache.http.client.BackoffManager backoffManager;

    // ========== МЕТОДЫ ==========

    public BackoffStrategyExec(org.apache.http.impl.execchain.ClientExecChain arg0, org.apache.http.client.ConnectionBackoffStrategy arg1, org.apache.http.client.BackoffManager arg2) {
        // Байткод инструкций: 24
        // Строковые константы: "HTTP client request executor", "Connection backoff strategy", "Backoff manager"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.execchain.BackoffStrategyExec.requestExecutor, org.apache.http.impl.execchain.BackoffStrategyExec.connectionBackoffStrategy, org.apache.http.impl.execchain.BackoffStrategyExec.backoffManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.client.methods.CloseableHttpResponse execute(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.client.methods.HttpRequestWrapper arg1, org.apache.http.client.protocol.HttpClientContext arg2, org.apache.http.client.methods.HttpExecutionAware arg3) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 87
        // Строковые константы: "HTTP route", "HTTP request", "HTTP context"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.execchain.ClientExecChain.execute, org.apache.http.client.methods.CloseableHttpResponse.close, org.apache.http.client.ConnectionBackoffStrategy.shouldBackoff, org.apache.http.client.BackoffManager.backOff и другие...
        // Доступ к полям: org.apache.http.impl.execchain.BackoffStrategyExec.requestExecutor, org.apache.http.impl.execchain.BackoffStrategyExec.connectionBackoffStrategy, org.apache.http.impl.execchain.BackoffStrategyExec.backoffManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
