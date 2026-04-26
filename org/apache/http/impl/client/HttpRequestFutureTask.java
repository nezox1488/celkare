package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/HttpRequestFutureTask.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpRequestFutureTask extends java.util.concurrent.FutureTask {

    // ========== ПОЛЯ ==========
    private final org.apache.http.client.methods.HttpUriRequest request;
    private final org.apache.http.impl.client.HttpRequestTaskCallable callable;

    // ========== МЕТОДЫ ==========

    public HttpRequestFutureTask(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.impl.client.HttpRequestTaskCallable arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.FutureTask.<init>
        // Доступ к полям: org.apache.http.impl.client.HttpRequestFutureTask.request, org.apache.http.impl.client.HttpRequestFutureTask.callable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancel(boolean arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.client.HttpRequestTaskCallable.cancel, org.apache.http.client.methods.HttpUriRequest.abort, java.util.concurrent.FutureTask.cancel
        // Доступ к полям: org.apache.http.impl.client.HttpRequestFutureTask.callable, org.apache.http.impl.client.HttpRequestFutureTask.request
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long scheduledTime() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.HttpRequestTaskCallable.getScheduled
        // Доступ к полям: org.apache.http.impl.client.HttpRequestFutureTask.callable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long startedTime() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.HttpRequestTaskCallable.getStarted
        // Доступ к полям: org.apache.http.impl.client.HttpRequestFutureTask.callable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long endedTime() {
        // Байткод инструкций: 13
        // Строковые константы: "Task is not done yet"
        // Вызовы методов: org.apache.http.impl.client.HttpRequestFutureTask.isDone, org.apache.http.impl.client.HttpRequestTaskCallable.getEnded, java.lang.IllegalStateException.<init>
        // Доступ к полям: org.apache.http.impl.client.HttpRequestFutureTask.callable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long requestDuration() {
        // Байткод инструкций: 15
        // Строковые константы: "Task is not done yet"
        // Вызовы методов: org.apache.http.impl.client.HttpRequestFutureTask.isDone, org.apache.http.impl.client.HttpRequestFutureTask.endedTime, org.apache.http.impl.client.HttpRequestFutureTask.startedTime, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long taskDuration() {
        // Байткод инструкций: 15
        // Строковые константы: "Task is not done yet"
        // Вызовы методов: org.apache.http.impl.client.HttpRequestFutureTask.isDone, org.apache.http.impl.client.HttpRequestFutureTask.endedTime, org.apache.http.impl.client.HttpRequestFutureTask.scheduledTime, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.client.methods.HttpUriRequest.getRequestLine, org.apache.http.RequestLine.getUri
        // Доступ к полям: org.apache.http.impl.client.HttpRequestFutureTask.request
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
