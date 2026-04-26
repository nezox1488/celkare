package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/UnpooledByteBufAllocator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class UnpooledByteBufAllocator extends io.netty.buffer.AbstractByteBufAllocator implements io.netty.buffer.ByteBufAllocatorMetricProvider {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric metric;
    private final boolean disableLeakDetector;
    private final boolean noCleaner;
    public static final io.netty.buffer.UnpooledByteBufAllocator DEFAULT;

    // ========== МЕТОДЫ ==========

    public UnpooledByteBufAllocator(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.UnpooledByteBufAllocator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnpooledByteBufAllocator(boolean arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.PlatformDependent.useDirectBufferNoCleaner, io.netty.buffer.UnpooledByteBufAllocator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnpooledByteBufAllocator(boolean arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.AbstractByteBufAllocator.<init>, io.netty.buffer.UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric.<init>, io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.util.internal.PlatformDependent.hasDirectBufferNoCleanerConstructor
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator.metric, io.netty.buffer.UnpooledByteBufAllocator.disableLeakDetector, io.netty.buffer.UnpooledByteBufAllocator.noCleaner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.ByteBuf newHeapBuffer(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.buffer.UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeHeapByteBuf.<init>, io.netty.buffer.UnpooledByteBufAllocator$InstrumentedUnpooledHeapByteBuf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.ByteBuf newDirectBuffer(int arg0, int arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.buffer.UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeNoCleanerDirectByteBuf.<init>, io.netty.buffer.UnpooledByteBufAllocator$InstrumentedUnpooledUnsafeDirectByteBuf.<init>, io.netty.buffer.UnpooledByteBufAllocator$InstrumentedUnpooledDirectByteBuf.<init>, io.netty.buffer.UnpooledByteBufAllocator.toLeakAwareBuffer
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator.noCleaner, io.netty.buffer.UnpooledByteBufAllocator.disableLeakDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf compositeHeapBuffer(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.<init>, io.netty.buffer.UnpooledByteBufAllocator.toLeakAwareBuffer
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator.disableLeakDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.CompositeByteBuf compositeDirectBuffer(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.<init>, io.netty.buffer.UnpooledByteBufAllocator.toLeakAwareBuffer
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator.disableLeakDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDirectBufferPooled() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.buffer.ByteBufAllocatorMetric metric() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator.metric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void incrementDirect(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.internal.LongCounter.add
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator.metric, io.netty.buffer.UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric.directCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void decrementDirect(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.internal.LongCounter.add
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator.metric, io.netty.buffer.UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric.directCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void incrementHeap(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.internal.LongCounter.add
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator.metric, io.netty.buffer.UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric.heapCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void decrementHeap(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.internal.LongCounter.add
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator.metric, io.netty.buffer.UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric.heapCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
