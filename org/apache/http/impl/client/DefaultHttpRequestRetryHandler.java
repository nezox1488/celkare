package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/DefaultHttpRequestRetryHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultHttpRequestRetryHandler implements org.apache.http.client.HttpRequestRetryHandler {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.client.DefaultHttpRequestRetryHandler INSTANCE;
    private final int retryCount;
    private final boolean requestSentRetryEnabled;
    private final java.util.Set nonRetriableClasses;

    // ========== МЕТОДЫ ==========

    protected DefaultHttpRequestRetryHandler(int arg0, boolean arg1, java.util.Collection arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.apache.http.impl.client.DefaultHttpRequestRetryHandler.retryCount, org.apache.http.impl.client.DefaultHttpRequestRetryHandler.requestSentRetryEnabled, org.apache.http.impl.client.DefaultHttpRequestRetryHandler.nonRetriableClasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpRequestRetryHandler(int arg0, boolean arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Arrays.asList, org.apache.http.impl.client.DefaultHttpRequestRetryHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpRequestRetryHandler() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.client.DefaultHttpRequestRetryHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean retryRequest(java.io.IOException arg0, int arg1, org.apache.http.protocol.HttpContext arg2) {
        // Байткод инструкций: 77
        // Строковые константы: "Exception parameter", "HTTP context"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.Object.getClass, java.util.Set.contains, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.http.impl.client.DefaultHttpRequestRetryHandler.retryCount, org.apache.http.impl.client.DefaultHttpRequestRetryHandler.nonRetriableClasses, org.apache.http.impl.client.DefaultHttpRequestRetryHandler.requestSentRetryEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isRequestSentRetryEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.DefaultHttpRequestRetryHandler.requestSentRetryEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getRetryCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.DefaultHttpRequestRetryHandler.retryCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean handleAsIdempotent(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean requestIsAborted(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.http.impl.client.RequestWrapper.getOriginal, org.apache.http.client.methods.HttpUriRequest.isAborted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
