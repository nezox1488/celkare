package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/DefaultThreadFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultThreadFactory implements java.util.concurrent.ThreadFactory {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicInteger poolId;
    private final java.util.concurrent.atomic.AtomicInteger nextId;
    private final java.lang.String prefix;
    private final boolean daemon;
    private final int priority;
    protected final java.lang.ThreadGroup threadGroup;

    // ========== МЕТОДЫ ==========

    public DefaultThreadFactory(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultThreadFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultThreadFactory(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultThreadFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultThreadFactory(java.lang.Class arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultThreadFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultThreadFactory(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultThreadFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultThreadFactory(java.lang.Class arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultThreadFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultThreadFactory(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultThreadFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultThreadFactory(java.lang.Class arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.DefaultThreadFactory.toPoolName, io.netty.util.concurrent.DefaultThreadFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String toPoolName(java.lang.Class arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "poolType", "unknown"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.String.length, java.lang.String.toLowerCase, java.lang.String.charAt
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public DefaultThreadFactory(java.lang.String arg0, boolean arg1, int arg2, java.lang.ThreadGroup arg3) {
        // Байткод инструкций: 62
        // Строковые константы: "poolName", "priority: ", " (expected: Thread.MIN_PRIORIT..."
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicInteger.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.util.concurrent.DefaultThreadFactory.nextId, io.netty.util.concurrent.DefaultThreadFactory.poolId, io.netty.util.concurrent.DefaultThreadFactory.prefix, io.netty.util.concurrent.DefaultThreadFactory.daemon, io.netty.util.concurrent.DefaultThreadFactory.priority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultThreadFactory(java.lang.String arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.System.getSecurityManager, java.lang.Thread.currentThread, java.lang.Thread.getThreadGroup, java.lang.SecurityManager.getThreadGroup, io.netty.util.concurrent.DefaultThreadFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Thread newThread(java.lang.Runnable arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocalRunnable.wrap, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.concurrent.atomic.AtomicInteger.incrementAndGet, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.util.concurrent.DefaultThreadFactory.prefix, io.netty.util.concurrent.DefaultThreadFactory.nextId, io.netty.util.concurrent.DefaultThreadFactory.daemon, io.netty.util.concurrent.DefaultThreadFactory.priority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Thread newThread(java.lang.Runnable arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocalThread.<init>
        // Доступ к полям: io.netty.util.concurrent.DefaultThreadFactory.threadGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
