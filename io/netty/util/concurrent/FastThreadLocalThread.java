package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/FastThreadLocalThread.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FastThreadLocalThread extends java.lang.Thread {

    // ========== ПОЛЯ ==========
    private final boolean cleanupFastThreadLocals;
    private io.netty.util.internal.InternalThreadLocalMap threadLocalMap;

    // ========== МЕТОДЫ ==========

    public FastThreadLocalThread() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Thread.<init>
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocalThread.cleanupFastThreadLocals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastThreadLocalThread(java.lang.Runnable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocalRunnable.wrap, java.lang.Thread.<init>
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocalThread.cleanupFastThreadLocals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastThreadLocalThread(java.lang.ThreadGroup arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocalRunnable.wrap, java.lang.Thread.<init>
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocalThread.cleanupFastThreadLocals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastThreadLocalThread(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Thread.<init>
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocalThread.cleanupFastThreadLocals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastThreadLocalThread(java.lang.ThreadGroup arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Thread.<init>
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocalThread.cleanupFastThreadLocals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastThreadLocalThread(java.lang.Runnable arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocalRunnable.wrap, java.lang.Thread.<init>
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocalThread.cleanupFastThreadLocals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastThreadLocalThread(java.lang.ThreadGroup arg0, java.lang.Runnable arg1, java.lang.String arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocalRunnable.wrap, java.lang.Thread.<init>
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocalThread.cleanupFastThreadLocals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastThreadLocalThread(java.lang.ThreadGroup arg0, java.lang.Runnable arg1, java.lang.String arg2, long arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocalRunnable.wrap, java.lang.Thread.<init>
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocalThread.cleanupFastThreadLocals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.util.internal.InternalThreadLocalMap threadLocalMap() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocalThread.threadLocalMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setThreadLocalMap(io.netty.util.internal.InternalThreadLocalMap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocalThread.threadLocalMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean willCleanupFastThreadLocals() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.concurrent.FastThreadLocalThread.cleanupFastThreadLocals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean willCleanupFastThreadLocals(java.lang.Thread arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocalThread.willCleanupFastThreadLocals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
