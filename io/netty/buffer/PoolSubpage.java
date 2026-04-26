package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PoolSubpage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PoolSubpage implements io.netty.buffer.PoolSubpageMetric {

    // ========== ПОЛЯ ==========
    final io.netty.buffer.PoolChunk chunk;
    private final int memoryMapIdx;
    private final int runOffset;
    private final int pageSize;
    private final long[] bitmap;
    io.netty.buffer.PoolSubpage prev;
    io.netty.buffer.PoolSubpage next;
    boolean doNotDestroy;
    int elemSize;
    private int maxNumElems;
    private int bitmapLength;
    private int nextAvail;
    private int numAvail;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    PoolSubpage(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.buffer.PoolSubpage.chunk, io.netty.buffer.PoolSubpage.memoryMapIdx, io.netty.buffer.PoolSubpage.runOffset, io.netty.buffer.PoolSubpage.elemSize, io.netty.buffer.PoolSubpage.pageSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    PoolSubpage(io.netty.buffer.PoolSubpage arg0, io.netty.buffer.PoolChunk arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, io.netty.buffer.PoolSubpage.init
        // Доступ к полям: io.netty.buffer.PoolSubpage.chunk, io.netty.buffer.PoolSubpage.memoryMapIdx, io.netty.buffer.PoolSubpage.runOffset, io.netty.buffer.PoolSubpage.pageSize, io.netty.buffer.PoolSubpage.bitmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void init(io.netty.buffer.PoolSubpage arg0, int arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.buffer.PoolSubpage.addToPool и другие...
        // Доступ к полям: io.netty.buffer.PoolSubpage.doNotDestroy, io.netty.buffer.PoolSubpage.elemSize, io.netty.buffer.PoolSubpage.pageSize, io.netty.buffer.PoolSubpage.numAvail, io.netty.buffer.PoolSubpage.maxNumElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long allocate() {
        // Байткод инструкций: 72
        // Числовые константы: -1
        // Вызовы методов: io.netty.buffer.PoolSubpage.toHandle, io.netty.buffer.PoolSubpage.getNextAvail, java.lang.AssertionError.<init>, io.netty.buffer.PoolSubpage.removeFromPool и другие...
        // Доступ к полям: io.netty.buffer.PoolSubpage.elemSize, io.netty.buffer.PoolSubpage.numAvail, io.netty.buffer.PoolSubpage.doNotDestroy, io.netty.buffer.PoolSubpage.$assertionsDisabled, io.netty.buffer.PoolSubpage.bitmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    boolean free(io.netty.buffer.PoolSubpage arg0, int arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.buffer.PoolSubpage.setNextAvail, io.netty.buffer.PoolSubpage.addToPool, io.netty.buffer.PoolSubpage.removeFromPool и другие...
        // Доступ к полям: io.netty.buffer.PoolSubpage.elemSize, io.netty.buffer.PoolSubpage.$assertionsDisabled, io.netty.buffer.PoolSubpage.bitmap, io.netty.buffer.PoolSubpage.numAvail, io.netty.buffer.PoolSubpage.maxNumElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void addToPool(io.netty.buffer.PoolSubpage arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.buffer.PoolSubpage.$assertionsDisabled, io.netty.buffer.PoolSubpage.prev, io.netty.buffer.PoolSubpage.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void removeFromPool() {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.buffer.PoolSubpage.$assertionsDisabled, io.netty.buffer.PoolSubpage.prev, io.netty.buffer.PoolSubpage.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setNextAvail(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.buffer.PoolSubpage.nextAvail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getNextAvail() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PoolSubpage.findNextAvail
        // Доступ к полям: io.netty.buffer.PoolSubpage.nextAvail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findNextAvail() {
        // Байткод инструкций: 33
        // Числовые константы: -1
        // Вызовы методов: io.netty.buffer.PoolSubpage.findNextAvail0
        // Доступ к полям: io.netty.buffer.PoolSubpage.bitmap, io.netty.buffer.PoolSubpage.bitmapLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findNextAvail0(int arg0, long arg1) {
        // Байткод инструкций: 38
        // Доступ к полям: io.netty.buffer.PoolSubpage.maxNumElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private long toHandle(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 4611686018427387904
        // Доступ к полям: io.netty.buffer.PoolSubpage.memoryMapIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 95
        // Строковые константы: "(", ": not in use)", "(" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.buffer.PoolSubpage.chunk, io.netty.buffer.PoolChunk.arena, io.netty.buffer.PoolSubpage.doNotDestroy, io.netty.buffer.PoolSubpage.maxNumElems, io.netty.buffer.PoolSubpage.numAvail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int maxNumElements() {
        // Байткод инструкций: 20
        // Доступ к полям: io.netty.buffer.PoolSubpage.chunk, io.netty.buffer.PoolChunk.arena, io.netty.buffer.PoolSubpage.maxNumElems
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int numAvailable() {
        // Байткод инструкций: 20
        // Доступ к полям: io.netty.buffer.PoolSubpage.chunk, io.netty.buffer.PoolChunk.arena, io.netty.buffer.PoolSubpage.numAvail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int elementSize() {
        // Байткод инструкций: 20
        // Доступ к полям: io.netty.buffer.PoolSubpage.chunk, io.netty.buffer.PoolChunk.arena, io.netty.buffer.PoolSubpage.elemSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int pageSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PoolSubpage.pageSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void destroy() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PoolChunk.destroy
        // Доступ к полям: io.netty.buffer.PoolSubpage.chunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
