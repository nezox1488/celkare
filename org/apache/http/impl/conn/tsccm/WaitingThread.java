package org.apache.http.impl.conn.tsccm;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/tsccm/WaitingThread.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WaitingThread {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.locks.Condition cond;
    private final org.apache.http.impl.conn.tsccm.RouteSpecificPool pool;
    private java.lang.Thread waiter;
    private boolean aborted;

    // ========== МЕТОДЫ ==========

    public WaitingThread(java.util.concurrent.locks.Condition arg0, org.apache.http.impl.conn.tsccm.RouteSpecificPool arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "Condition"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.conn.tsccm.WaitingThread.cond, org.apache.http.impl.conn.tsccm.WaitingThread.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.concurrent.locks.Condition getCondition() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.WaitingThread.cond
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.impl.conn.tsccm.RouteSpecificPool getPool() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.WaitingThread.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Thread getThread() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.WaitingThread.waiter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean await(java.util.Date arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 75
        // Строковые константы: "A thread is already waiting on...", "\nwaiter: ", "Operation interrupted" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Thread.currentThread, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.WaitingThread.waiter, org.apache.http.impl.conn.tsccm.WaitingThread.aborted, org.apache.http.impl.conn.tsccm.WaitingThread.cond
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void wakeup() {
        // Байткод инструкций: 13
        // Строковые константы: "Nobody waiting on this object."
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.util.concurrent.locks.Condition.signalAll
        // Доступ к полям: org.apache.http.impl.conn.tsccm.WaitingThread.waiter, org.apache.http.impl.conn.tsccm.WaitingThread.cond
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void interrupt() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.locks.Condition.signalAll
        // Доступ к полям: org.apache.http.impl.conn.tsccm.WaitingThread.aborted, org.apache.http.impl.conn.tsccm.WaitingThread.cond
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
