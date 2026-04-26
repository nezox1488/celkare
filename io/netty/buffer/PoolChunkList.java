package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PoolChunkList.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PoolChunkList implements io.netty.buffer.PoolChunkListMetric {

    // ========== ПОЛЯ ==========
    private static final java.util.Iterator EMPTY_METRICS;
    private final io.netty.buffer.PoolArena arena;
    private final io.netty.buffer.PoolChunkList nextList;
    private final int minUsage;
    private final int maxUsage;
    private final int maxCapacity;
    private io.netty.buffer.PoolChunk head;
    private io.netty.buffer.PoolChunkList prevList;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    PoolChunkList(io.netty.buffer.PoolArena arg0, io.netty.buffer.PoolChunkList arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.<init>, java.lang.AssertionError.<init>, io.netty.buffer.PoolChunkList.calculateMaxCapacity
        // Доступ к полям: io.netty.buffer.PoolChunkList.$assertionsDisabled, io.netty.buffer.PoolChunkList.arena, io.netty.buffer.PoolChunkList.nextList, io.netty.buffer.PoolChunkList.minUsage, io.netty.buffer.PoolChunkList.maxUsage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int calculateMaxCapacity(int arg0, int arg1) {
        // Байткод инструкций: 20
        // Числовые константы: 100, 100
        // Вызовы методов: io.netty.buffer.PoolChunkList.minUsage0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void prevList(io.netty.buffer.PoolChunkList arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.buffer.PoolChunkList.$assertionsDisabled, io.netty.buffer.PoolChunkList.prevList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean allocate(io.netty.buffer.PooledByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 53
        // Вызовы методов: io.netty.buffer.PoolChunk.allocate, io.netty.buffer.PoolChunk.initBuf, io.netty.buffer.PoolChunk.usage, io.netty.buffer.PoolChunkList.remove, io.netty.buffer.PoolChunkList.add и другие...
        // Доступ к полям: io.netty.buffer.PoolChunkList.head, io.netty.buffer.PoolChunkList.maxCapacity, io.netty.buffer.PoolChunk.next, io.netty.buffer.PoolChunkList.maxUsage, io.netty.buffer.PoolChunkList.nextList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean free(io.netty.buffer.PoolChunk arg0, long arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.PoolChunk.free, io.netty.buffer.PoolChunk.usage, io.netty.buffer.PoolChunkList.remove, io.netty.buffer.PoolChunkList.move0
        // Доступ к полям: io.netty.buffer.PoolChunkList.minUsage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean move(io.netty.buffer.PoolChunk arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.buffer.PoolChunk.usage, java.lang.AssertionError.<init>, io.netty.buffer.PoolChunkList.move0, io.netty.buffer.PoolChunkList.add0
        // Доступ к полям: io.netty.buffer.PoolChunkList.$assertionsDisabled, io.netty.buffer.PoolChunkList.maxUsage, io.netty.buffer.PoolChunkList.minUsage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean move0(io.netty.buffer.PoolChunk arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.PoolChunk.usage, java.lang.AssertionError.<init>, io.netty.buffer.PoolChunkList.move
        // Доступ к полям: io.netty.buffer.PoolChunkList.prevList, io.netty.buffer.PoolChunkList.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void add(io.netty.buffer.PoolChunk arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.PoolChunk.usage, io.netty.buffer.PoolChunkList.add, io.netty.buffer.PoolChunkList.add0
        // Доступ к полям: io.netty.buffer.PoolChunkList.maxUsage, io.netty.buffer.PoolChunkList.nextList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void add0(io.netty.buffer.PoolChunk arg0) {
        // Байткод инструкций: 33
        // Доступ к полям: io.netty.buffer.PoolChunk.parent, io.netty.buffer.PoolChunkList.head, io.netty.buffer.PoolChunk.prev, io.netty.buffer.PoolChunk.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void remove(io.netty.buffer.PoolChunk arg0) {
        // Байткод инструкций: 32
        // Доступ к полям: io.netty.buffer.PoolChunkList.head, io.netty.buffer.PoolChunk.next, io.netty.buffer.PoolChunk.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int minUsage() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PoolChunkList.minUsage0
        // Доступ к полям: io.netty.buffer.PoolChunkList.minUsage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int maxUsage() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: io.netty.buffer.PoolChunkList.maxUsage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int minUsage0(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add, java.util.List.iterator
        // Доступ к полям: io.netty.buffer.PoolChunkList.arena, io.netty.buffer.PoolChunkList.head, io.netty.buffer.PoolChunkList.EMPTY_METRICS, io.netty.buffer.PoolChunk.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 55
        // Строковые константы: "none"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.buffer.PoolChunkList.arena, io.netty.buffer.PoolChunkList.head, io.netty.buffer.PoolChunk.next, io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void destroy(io.netty.buffer.PoolArena arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.PoolArena.destroyChunk
        // Доступ к полям: io.netty.buffer.PoolChunkList.head, io.netty.buffer.PoolChunk.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
