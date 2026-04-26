package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/Recycler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class Recycler {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.util.Recycler$Handle NOOP_HANDLE;
    private static final java.util.concurrent.atomic.AtomicInteger ID_GENERATOR;
    private static final int OWN_THREAD_ID;
    private static final int DEFAULT_INITIAL_MAX_CAPACITY_PER_THREAD = 4096;
    private static final int DEFAULT_MAX_CAPACITY_PER_THREAD;
    private static final int INITIAL_CAPACITY;
    private static final int MAX_SHARED_CAPACITY_FACTOR;
    private static final int MAX_DELAYED_QUEUES_PER_THREAD;
    private static final int LINK_CAPACITY;
    private static final int RATIO;
    private final int maxCapacityPerThread;
    private final int maxSharedCapacityFactor;
    private final int ratioMask;
    private final int maxDelayedQueuesPerThread;
    private final io.netty.util.concurrent.FastThreadLocal threadLocal;
    private static final io.netty.util.concurrent.FastThreadLocal DELAYED_RECYCLED;

    // ========== МЕТОДЫ ==========

    protected Recycler() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.Recycler.<init>
        // Доступ к полям: io.netty.util.Recycler.DEFAULT_MAX_CAPACITY_PER_THREAD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Recycler(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.Recycler.<init>
        // Доступ к полям: io.netty.util.Recycler.MAX_SHARED_CAPACITY_FACTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Recycler(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.Recycler.<init>
        // Доступ к полям: io.netty.util.Recycler.RATIO, io.netty.util.Recycler.MAX_DELAYED_QUEUES_PER_THREAD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Recycler(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.Recycler$2.<init>, io.netty.util.internal.MathUtil.safeFindNextPositivePowerOfTwo, java.lang.Math.max
        // Доступ к полям: io.netty.util.Recycler.threadLocal, io.netty.util.Recycler.ratioMask, io.netty.util.Recycler.maxCapacityPerThread, io.netty.util.Recycler.maxSharedCapacityFactor, io.netty.util.Recycler.maxDelayedQueuesPerThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object get() {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.util.Recycler.newObject, io.netty.util.concurrent.FastThreadLocal.get, io.netty.util.Recycler$Stack.pop, io.netty.util.Recycler$Stack.newHandle, io.netty.util.Recycler$DefaultHandle.access$502
        // Доступ к полям: io.netty.util.Recycler.maxCapacityPerThread, io.netty.util.Recycler.NOOP_HANDLE, io.netty.util.Recycler.threadLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean recycle(java.lang.Object arg0, io.netty.util.Recycler$Handle arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.util.Recycler$DefaultHandle.access$600, io.netty.util.Recycler$DefaultHandle.recycle
        // Доступ к полям: io.netty.util.Recycler.NOOP_HANDLE, io.netty.util.Recycler$Stack.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final int threadLocalCapacity() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.get, io.netty.util.Recycler$Stack.access$700
        // Доступ к полям: io.netty.util.Recycler.threadLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final int threadLocalSize() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.get, io.netty.util.Recycler$Stack.access$800
        // Доступ к полям: io.netty.util.Recycler.threadLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract java.lang.Object newObject(io.netty.util.Recycler$Handle arg0);

    static int access$000(io.netty.util.Recycler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler.maxCapacityPerThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(io.netty.util.Recycler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler.maxSharedCapacityFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(io.netty.util.Recycler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler.ratioMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(io.netty.util.Recycler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.Recycler.maxDelayedQueuesPerThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.util.concurrent.FastThreadLocal access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.Recycler.DELAYED_RECYCLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$900() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.Recycler.LINK_CAPACITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.concurrent.atomic.AtomicInteger access$1000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.Recycler.ID_GENERATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$1500() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.Recycler.INITIAL_CAPACITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$1900() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.Recycler.OWN_THREAD_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
