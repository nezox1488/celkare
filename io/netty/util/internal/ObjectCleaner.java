package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/ObjectCleaner.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ObjectCleaner {

    // ========== ПОЛЯ ==========
    private static final int REFERENCE_QUEUE_POLL_TIMEOUT_MS;
    static final java.lang.String CLEANER_THREAD_NAME;
    private static final java.util.Set LIVE_SET;
    private static final java.lang.ref.ReferenceQueue REFERENCE_QUEUE;
    private static final java.util.concurrent.atomic.AtomicBoolean CLEANER_RUNNING;
    private static final java.lang.Runnable CLEANER_TASK;

    // ========== МЕТОДЫ ==========

    public static void register(java.lang.Object arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 42
        // Строковые константы: "cleanupTask"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.internal.ObjectCleaner$AutomaticCleanerReference.<init>, java.util.Set.add, java.util.concurrent.atomic.AtomicBoolean.compareAndSet, io.netty.util.concurrent.FastThreadLocalThread.<init>
        // Доступ к полям: io.netty.util.internal.ObjectCleaner.LIVE_SET, io.netty.util.internal.ObjectCleaner.CLEANER_RUNNING, io.netty.util.internal.ObjectCleaner.CLEANER_TASK, io.netty.util.internal.ObjectCleaner.CLEANER_THREAD_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getLiveSetCount() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.Set.size
        // Доступ к полям: io.netty.util.internal.ObjectCleaner.LIVE_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private ObjectCleaner() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Set access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.ObjectCleaner.LIVE_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.ObjectCleaner.REFERENCE_QUEUE_POLL_TIMEOUT_MS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.ref.ReferenceQueue access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.ObjectCleaner.REFERENCE_QUEUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.atomic.AtomicBoolean access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.ObjectCleaner.CLEANER_RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
