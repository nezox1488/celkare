package org.apache.http.client.methods;

// Декомпилировано с демаппингом из: org/apache/http/client/methods/AbstractExecutionAwareRequest.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractExecutionAwareRequest extends org.apache.http.message.AbstractHttpMessage implements org.apache.http.client.methods.HttpExecutionAware, org.apache.http.client.methods.AbortableHttpRequest, java.lang.Cloneable, org.apache.http.HttpRequest {

    // ========== ПОЛЯ ==========
    private java.util.concurrent.locks.Lock abortLock;
    private volatile boolean aborted;
    private volatile org.apache.http.concurrent.Cancellable cancellable;

    // ========== МЕТОДЫ ==========

    protected AbstractExecutionAwareRequest() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.message.AbstractHttpMessage.<init>, java.util.concurrent.locks.ReentrantLock.<init>
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest.abortLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setConnectionRequest(org.apache.http.conn.ClientConnectionRequest arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, org.apache.http.client.methods.AbstractExecutionAwareRequest$1.<init>, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest.aborted, org.apache.http.client.methods.AbstractExecutionAwareRequest.abortLock, org.apache.http.client.methods.AbstractExecutionAwareRequest.cancellable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setReleaseTrigger(org.apache.http.conn.ConnectionReleaseTrigger arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, org.apache.http.client.methods.AbstractExecutionAwareRequest$2.<init>, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest.aborted, org.apache.http.client.methods.AbstractExecutionAwareRequest.abortLock, org.apache.http.client.methods.AbstractExecutionAwareRequest.cancellable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cancelExecution() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.concurrent.Cancellable.cancel
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest.cancellable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void abort() {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, org.apache.http.client.methods.AbstractExecutionAwareRequest.cancelExecution, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest.aborted, org.apache.http.client.methods.AbstractExecutionAwareRequest.abortLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAborted() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest.aborted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setCancellable(org.apache.http.concurrent.Cancellable arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest.aborted, org.apache.http.client.methods.AbstractExecutionAwareRequest.abortLock, org.apache.http.client.methods.AbstractExecutionAwareRequest.cancellable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Object.clone, org.apache.http.client.utils.CloneUtils.cloneObject, java.util.concurrent.locks.ReentrantLock.<init>
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest.headergroup, org.apache.http.client.methods.AbstractExecutionAwareRequest.params, org.apache.http.client.methods.AbstractExecutionAwareRequest.abortLock, org.apache.http.client.methods.AbstractExecutionAwareRequest.cancellable, org.apache.http.client.methods.AbstractExecutionAwareRequest.aborted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void completed() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest.abortLock, org.apache.http.client.methods.AbstractExecutionAwareRequest.cancellable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, org.apache.http.client.methods.AbstractExecutionAwareRequest.cancelExecution, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.client.methods.AbstractExecutionAwareRequest.abortLock, org.apache.http.client.methods.AbstractExecutionAwareRequest.aborted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
