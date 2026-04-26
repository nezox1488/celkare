package org.apache.http.impl;

// Декомпилировано с демаппингом из: org/apache/http/impl/HttpConnectionMetricsImpl.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpConnectionMetricsImpl implements org.apache.http.HttpConnectionMetrics {

    // ========== ПОЛЯ ==========
    public static final java.lang.String REQUEST_COUNT = "http.request-count";
    public static final java.lang.String RESPONSE_COUNT = "http.response-count";
    public static final java.lang.String SENT_BYTES_COUNT = "http.sent-bytes-count";
    public static final java.lang.String RECEIVED_BYTES_COUNT = "http.received-bytes-count";
    private final org.apache.http.io.HttpTransportMetrics inTransportMetric;
    private final org.apache.http.io.HttpTransportMetrics outTransportMetric;
    private long requestCount;
    private long responseCount;
    private java.util.Map metricsCache;

    // ========== МЕТОДЫ ==========

    public HttpConnectionMetricsImpl(org.apache.http.io.HttpTransportMetrics arg0, org.apache.http.io.HttpTransportMetrics arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.HttpConnectionMetricsImpl.requestCount, org.apache.http.impl.HttpConnectionMetricsImpl.responseCount, org.apache.http.impl.HttpConnectionMetricsImpl.inTransportMetric, org.apache.http.impl.HttpConnectionMetricsImpl.outTransportMetric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getReceivedBytesCount() {
        // Байткод инструкций: 10
        // Числовые константы: -1
        // Вызовы методов: org.apache.http.io.HttpTransportMetrics.getBytesTransferred
        // Доступ к полям: org.apache.http.impl.HttpConnectionMetricsImpl.inTransportMetric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getSentBytesCount() {
        // Байткод инструкций: 10
        // Числовые константы: -1
        // Вызовы методов: org.apache.http.io.HttpTransportMetrics.getBytesTransferred
        // Доступ к полям: org.apache.http.impl.HttpConnectionMetricsImpl.outTransportMetric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getRequestCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.HttpConnectionMetricsImpl.requestCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void incrementRequestCount() {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.http.impl.HttpConnectionMetricsImpl.requestCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getResponseCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.HttpConnectionMetricsImpl.responseCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void incrementResponseCount() {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.http.impl.HttpConnectionMetricsImpl.responseCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getMetric(java.lang.String arg0) {
        // Байткод инструкций: 67
        // Строковые константы: "http.request-count", "http.response-count", "http.received-bytes-count" и еще 1
        // Вызовы методов: java.util.Map.get, java.lang.String.equals, java.lang.Long.valueOf, org.apache.http.io.HttpTransportMetrics.getBytesTransferred и другие...
        // Доступ к полям: org.apache.http.impl.HttpConnectionMetricsImpl.metricsCache, org.apache.http.impl.HttpConnectionMetricsImpl.requestCount, org.apache.http.impl.HttpConnectionMetricsImpl.responseCount, org.apache.http.impl.HttpConnectionMetricsImpl.inTransportMetric, org.apache.http.impl.HttpConnectionMetricsImpl.outTransportMetric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMetric(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.put
        // Доступ к полям: org.apache.http.impl.HttpConnectionMetricsImpl.metricsCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.io.HttpTransportMetrics.reset
        // Доступ к полям: org.apache.http.impl.HttpConnectionMetricsImpl.outTransportMetric, org.apache.http.impl.HttpConnectionMetricsImpl.inTransportMetric, org.apache.http.impl.HttpConnectionMetricsImpl.requestCount, org.apache.http.impl.HttpConnectionMetricsImpl.responseCount, org.apache.http.impl.HttpConnectionMetricsImpl.metricsCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
