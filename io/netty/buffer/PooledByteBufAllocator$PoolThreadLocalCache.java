package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PooledByteBufAllocator$PoolThreadLocalCache.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PooledByteBufAllocator$PoolThreadLocalCache extends io.netty.util.concurrent.FastThreadLocal {

    // ========== ПОЛЯ ==========
    private final boolean useCacheForAllThreads;
    final io.netty.buffer.PooledByteBufAllocator this$0;

    // ========== МЕТОДЫ ==========

    PooledByteBufAllocator$PoolThreadLocalCache(io.netty.buffer.PooledByteBufAllocator arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.<init>
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache.this$0, io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache.useCacheForAllThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized io.netty.buffer.PoolThreadCache initialValue() {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.access$000, io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache.leastUsedArena, io.netty.buffer.PooledByteBufAllocator.access$100, java.lang.Thread.currentThread, io.netty.buffer.PooledByteBufAllocator.access$200
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache.this$0, io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache.useCacheForAllThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void onRemoval(io.netty.buffer.PoolThreadCache arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.PoolThreadCache.free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.buffer.PoolArena leastUsedArena(io.netty.buffer.PoolArena[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get
        // Доступ к полям: io.netty.buffer.PoolArena.numThreadCaches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void onRemoval(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache.onRemoval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object initialValue() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator$PoolThreadLocalCache.initialValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
