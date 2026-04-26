package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PoolThreadCache$MemoryRegionCache.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class PoolThreadCache$MemoryRegionCache {

    // ========== ПОЛЯ ==========
    private final int size;
    private final java.util.Queue queue;
    private final io.netty.buffer.PoolArena$SizeClass sizeClass;
    private int allocations;
    private static final io.netty.util.Recycler RECYCLER;

    // ========== МЕТОДЫ ==========

    PoolThreadCache$MemoryRegionCache(int arg0, io.netty.buffer.PoolArena$SizeClass arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.MathUtil.safeFindNextPositivePowerOfTwo, io.netty.util.internal.PlatformDependent.newFixedMpscQueue
        // Доступ к полям: io.netty.buffer.PoolThreadCache$MemoryRegionCache.size, io.netty.buffer.PoolThreadCache$MemoryRegionCache.queue, io.netty.buffer.PoolThreadCache$MemoryRegionCache.sizeClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void initBuf(io.netty.buffer.PoolChunk arg0, long arg1, io.netty.buffer.PooledByteBuf arg2, int arg3);

    public final boolean add(io.netty.buffer.PoolChunk arg0, long arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.PoolThreadCache$MemoryRegionCache.newEntry, java.util.Queue.offer, io.netty.buffer.PoolThreadCache$MemoryRegionCache$Entry.recycle
        // Доступ к полям: io.netty.buffer.PoolThreadCache$MemoryRegionCache.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean allocate(io.netty.buffer.PooledByteBuf arg0, int arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Queue.poll, io.netty.buffer.PoolThreadCache$MemoryRegionCache.initBuf, io.netty.buffer.PoolThreadCache$MemoryRegionCache$Entry.recycle
        // Доступ к полям: io.netty.buffer.PoolThreadCache$MemoryRegionCache.queue, io.netty.buffer.PoolThreadCache$MemoryRegionCache$Entry.chunk, io.netty.buffer.PoolThreadCache$MemoryRegionCache$Entry.handle, io.netty.buffer.PoolThreadCache$MemoryRegionCache.allocations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int free() {
        // Байткод инструкций: 4
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.PoolThreadCache$MemoryRegionCache.free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int free(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Queue.poll, io.netty.buffer.PoolThreadCache$MemoryRegionCache.freeEntry
        // Доступ к полям: io.netty.buffer.PoolThreadCache$MemoryRegionCache.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void trim() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.PoolThreadCache$MemoryRegionCache.free
        // Доступ к полям: io.netty.buffer.PoolThreadCache$MemoryRegionCache.size, io.netty.buffer.PoolThreadCache$MemoryRegionCache.allocations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void freeEntry(io.netty.buffer.PoolThreadCache$MemoryRegionCache$Entry arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.PoolThreadCache$MemoryRegionCache$Entry.recycle, io.netty.buffer.PoolArena.freeChunk
        // Доступ к полям: io.netty.buffer.PoolThreadCache$MemoryRegionCache$Entry.chunk, io.netty.buffer.PoolThreadCache$MemoryRegionCache$Entry.handle, io.netty.buffer.PoolChunk.arena, io.netty.buffer.PoolThreadCache$MemoryRegionCache.sizeClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.buffer.PoolThreadCache$MemoryRegionCache$Entry newEntry(io.netty.buffer.PoolChunk arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.Recycler.get
        // Доступ к полям: io.netty.buffer.PoolThreadCache$MemoryRegionCache.RECYCLER, io.netty.buffer.PoolThreadCache$MemoryRegionCache$Entry.chunk, io.netty.buffer.PoolThreadCache$MemoryRegionCache$Entry.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
