package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/DefaultServiceUnavailableRetryStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultServiceUnavailableRetryStrategy implements org.apache.http.client.ServiceUnavailableRetryStrategy {

    // ========== ПОЛЯ ==========
    private final int maxRetries;
    private final long retryInterval;

    // ========== МЕТОДЫ ==========

    public DefaultServiceUnavailableRetryStrategy(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "Max retries", "Retry interval"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.positive
        // Доступ к полям: org.apache.http.impl.client.DefaultServiceUnavailableRetryStrategy.maxRetries, org.apache.http.impl.client.DefaultServiceUnavailableRetryStrategy.retryInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultServiceUnavailableRetryStrategy() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.DefaultServiceUnavailableRetryStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean retryRequest(org.apache.http.HttpResponse arg0, int arg1, org.apache.http.protocol.HttpContext arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.http.HttpResponse.getStatusLine, org.apache.http.StatusLine.getStatusCode
        // Доступ к полям: org.apache.http.impl.client.DefaultServiceUnavailableRetryStrategy.maxRetries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getRetryInterval() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.DefaultServiceUnavailableRetryStrategy.retryInterval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
