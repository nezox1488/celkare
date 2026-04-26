package org.apache.http.concurrent;

// Декомпилировано с демаппингом из: org/apache/http/concurrent/BasicFuture.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicFuture implements java.util.concurrent.Future, org.apache.http.concurrent.Cancellable {

    // ========== ПОЛЯ ==========
    private final org.apache.http.concurrent.FutureCallback callback;
    private volatile boolean completed;
    private volatile boolean cancelled;
    private volatile java.lang.Object result;
    private volatile java.lang.Exception field225;

    // ========== МЕТОДЫ ==========

    public BasicFuture(org.apache.http.concurrent.FutureCallback arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.concurrent.BasicFuture.callback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCancelled() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.concurrent.BasicFuture.cancelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDone() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.concurrent.BasicFuture.completed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.Object getResult() throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.concurrent.ExecutionException.<init>
        // Доступ к полям: org.apache.http.concurrent.BasicFuture.ex, org.apache.http.concurrent.BasicFuture.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.lang.Object get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.wait, org.apache.http.concurrent.BasicFuture.getResult
        // Доступ к полям: org.apache.http.concurrent.BasicFuture.completed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.lang.Object get(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 60
        // Строковые константы: "Time unit"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.concurrent.TimeUnit.toMillis, java.lang.System.currentTimeMillis, org.apache.http.concurrent.BasicFuture.getResult, java.util.concurrent.TimeoutException.<init> и другие...
        // Доступ к полям: org.apache.http.concurrent.BasicFuture.completed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean completed(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.notifyAll, org.apache.http.concurrent.FutureCallback.completed
        // Доступ к полям: org.apache.http.concurrent.BasicFuture.completed, org.apache.http.concurrent.BasicFuture.result, org.apache.http.concurrent.BasicFuture.callback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean failed(java.lang.Exception arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.notifyAll, org.apache.http.concurrent.FutureCallback.failed
        // Доступ к полям: org.apache.http.concurrent.BasicFuture.completed, org.apache.http.concurrent.BasicFuture.ex, org.apache.http.concurrent.BasicFuture.callback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean cancel(boolean arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.Object.notifyAll, org.apache.http.concurrent.FutureCallback.cancelled
        // Доступ к полям: org.apache.http.concurrent.BasicFuture.completed, org.apache.http.concurrent.BasicFuture.cancelled, org.apache.http.concurrent.BasicFuture.callback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean cancel() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.concurrent.BasicFuture.cancel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
