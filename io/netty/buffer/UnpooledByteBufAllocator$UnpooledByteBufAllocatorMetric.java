package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric implements io.netty.buffer.ByteBufAllocatorMetric {

    // ========== ПОЛЯ ==========
    final io.netty.util.internal.LongCounter directCounter;
    final io.netty.util.internal.LongCounter heapCounter;

    // ========== МЕТОДЫ ==========

    private UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.PlatformDependent.newLongCounter
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric.directCounter, io.netty.buffer.UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric.heapCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long usedHeapMemory() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.LongCounter.value
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric.heapCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long usedDirectMemory() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.LongCounter.value
        // Доступ к полям: io.netty.buffer.UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric.directCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: "(usedHeapMemory: ", "; usedDirectMemory: "
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.buffer.UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric.usedHeapMemory, io.netty.buffer.UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric.usedDirectMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric(io.netty.buffer.UnpooledByteBufAllocator$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
