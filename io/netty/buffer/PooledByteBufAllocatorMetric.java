package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PooledByteBufAllocatorMetric.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class PooledByteBufAllocatorMetric implements io.netty.buffer.ByteBufAllocatorMetric {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.PooledByteBufAllocator allocator;

    // ========== МЕТОДЫ ==========

    PooledByteBufAllocatorMetric(io.netty.buffer.PooledByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocatorMetric.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int numHeapArenas() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.numHeapArenas
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocatorMetric.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int numDirectArenas() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.numDirectArenas
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocatorMetric.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List heapArenas() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.heapArenas
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocatorMetric.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List directArenas() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.directArenas
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocatorMetric.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int numThreadLocalCaches() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.numThreadLocalCaches
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocatorMetric.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int tinyCacheSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.tinyCacheSize
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocatorMetric.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int smallCacheSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.smallCacheSize
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocatorMetric.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int normalCacheSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.normalCacheSize
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocatorMetric.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int chunkSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.chunkSize
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocatorMetric.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long usedHeapMemory() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.usedHeapMemory
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocatorMetric.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long usedDirectMemory() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PooledByteBufAllocator.usedDirectMemory
        // Доступ к полям: io.netty.buffer.PooledByteBufAllocatorMetric.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 60
        // Строковые константы: "(usedHeapMemory: ", "; usedDirectMemory: ", "; numHeapArenas: " и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.buffer.PooledByteBufAllocatorMetric.usedHeapMemory, io.netty.buffer.PooledByteBufAllocatorMetric.usedDirectMemory и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
