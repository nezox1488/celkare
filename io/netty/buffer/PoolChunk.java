package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PoolChunk.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PoolChunk implements io.netty.buffer.PoolChunkMetric {

    // ========== ПОЛЯ ==========
    private static final int INTEGER_SIZE_MINUS_ONE = 31;
    final io.netty.buffer.PoolArena arena;
    final java.lang.Object memory;
    final boolean unpooled;
    final int offset;
    private final byte[] memoryMap;
    private final byte[] depthMap;
    private final io.netty.buffer.PoolSubpage[] subpages;
    private final int subpageOverflowMask;
    private final int pageSize;
    private final int pageShifts;
    private final int maxOrder;
    private final int chunkSize;
    private final int log2ChunkSize;
    private final int maxSubpageAllocs;
    private final byte unusable;
    private int freeBytes;
    io.netty.buffer.PoolChunkList parent;
    io.netty.buffer.PoolChunk prev;
    io.netty.buffer.PoolChunk next;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    PoolChunk(io.netty.buffer.PoolArena arg0, java.lang.Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 126
        // Строковые константы: "maxOrder should be < 30, but i..."
        // Вызовы методов: java.lang.Object.<init>, io.netty.buffer.PoolChunk.log2, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.buffer.PoolChunk.unpooled, io.netty.buffer.PoolChunk.arena, io.netty.buffer.PoolChunk.memory, io.netty.buffer.PoolChunk.pageSize, io.netty.buffer.PoolChunk.pageShifts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    PoolChunk(io.netty.buffer.PoolArena arg0, java.lang.Object arg1, int arg2, int arg3) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Object.<init>, io.netty.buffer.PoolChunk.log2 и другие...
        // Доступ к полям: io.netty.buffer.PoolChunk.unpooled, io.netty.buffer.PoolChunk.arena, io.netty.buffer.PoolChunk.memory, io.netty.buffer.PoolChunk.offset, io.netty.buffer.PoolChunk.memoryMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.buffer.PoolSubpage[] newSubpageArray(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int usage() {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.buffer.PoolChunk.usage
        // Доступ к полям: io.netty.buffer.PoolChunk.arena, io.netty.buffer.PoolChunk.freeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int usage(int arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 100
        // Доступ к полям: io.netty.buffer.PoolChunk.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    long allocate(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PoolChunk.allocateRun, io.netty.buffer.PoolChunk.allocateSubpage
        // Доступ к полям: io.netty.buffer.PoolChunk.subpageOverflowMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void updateParentsAlloc(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.buffer.PoolChunk.value, io.netty.buffer.PoolChunk.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateParentsFree(int arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.buffer.PoolChunk.depth, io.netty.buffer.PoolChunk.value, io.netty.buffer.PoolChunk.setValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int allocateNode(int arg0) {
        // Байткод инструкций: 99
        // Строковые константы: "val = %d, id & initial = %d, d..."
        // Вызовы методов: io.netty.buffer.PoolChunk.value, java.lang.Byte.valueOf, java.lang.Integer.valueOf, java.lang.String.format, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: io.netty.buffer.PoolChunk.$assertionsDisabled, io.netty.buffer.PoolChunk.unusable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private long allocateRun(int arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.buffer.PoolChunk.log2, io.netty.buffer.PoolChunk.allocateNode, io.netty.buffer.PoolChunk.runLength
        // Доступ к полям: io.netty.buffer.PoolChunk.maxOrder, io.netty.buffer.PoolChunk.pageShifts, io.netty.buffer.PoolChunk.freeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long allocateSubpage(int arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: io.netty.buffer.PoolArena.findSubpagePoolHead, io.netty.buffer.PoolChunk.allocateNode, io.netty.buffer.PoolChunk.subpageIdx, io.netty.buffer.PoolChunk.runOffset, io.netty.buffer.PoolSubpage.<init> и другие...
        // Доступ к полям: io.netty.buffer.PoolChunk.arena, io.netty.buffer.PoolChunk.maxOrder, io.netty.buffer.PoolChunk.subpages, io.netty.buffer.PoolChunk.pageSize, io.netty.buffer.PoolChunk.freeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void free(long arg0) {
        // Байткод инструкций: 81
        // Числовые константы: 1073741823
        // Вызовы методов: io.netty.buffer.PoolChunk.memoryMapIdx, io.netty.buffer.PoolChunk.bitmapIdx, io.netty.buffer.PoolChunk.subpageIdx, java.lang.AssertionError.<init>, io.netty.buffer.PoolArena.findSubpagePoolHead и другие...
        // Доступ к полям: io.netty.buffer.PoolChunk.subpages, io.netty.buffer.PoolChunk.$assertionsDisabled, io.netty.buffer.PoolSubpage.doNotDestroy, io.netty.buffer.PoolChunk.arena, io.netty.buffer.PoolSubpage.elemSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void initBuf(io.netty.buffer.PooledByteBuf arg0, long arg1, int arg2) {
        // Байткод инструкций: 53
        // Вызовы методов: io.netty.buffer.PoolChunk.memoryMapIdx, io.netty.buffer.PoolChunk.bitmapIdx, io.netty.buffer.PoolChunk.value, java.lang.String.valueOf, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: io.netty.buffer.PoolChunk.$assertionsDisabled, io.netty.buffer.PoolChunk.unusable, io.netty.buffer.PoolChunk.offset, io.netty.buffer.PoolChunk.arena, io.netty.buffer.PoolArena.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void initBufWithSubpage(io.netty.buffer.PooledByteBuf arg0, long arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PoolChunk.bitmapIdx, io.netty.buffer.PoolChunk.initBufWithSubpage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initBufWithSubpage(io.netty.buffer.PooledByteBuf arg0, long arg1, int arg2, int arg3) {
        // Байткод инструкций: 65
        // Числовые константы: 1073741823
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.buffer.PoolChunk.memoryMapIdx, io.netty.buffer.PoolChunk.subpageIdx, io.netty.buffer.PoolChunk.runOffset, io.netty.buffer.PooledByteBufAllocator.threadCache и другие...
        // Доступ к полям: io.netty.buffer.PoolChunk.$assertionsDisabled, io.netty.buffer.PoolChunk.subpages, io.netty.buffer.PoolSubpage.doNotDestroy, io.netty.buffer.PoolSubpage.elemSize, io.netty.buffer.PoolChunk.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte value(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.buffer.PoolChunk.memoryMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void setValue(int arg0, byte arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.buffer.PoolChunk.memoryMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte depth(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.buffer.PoolChunk.depthMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int log2(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.numberOfLeadingZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int runLength(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.buffer.PoolChunk.depth
        // Доступ к полям: io.netty.buffer.PoolChunk.log2ChunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int runOffset(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.buffer.PoolChunk.depth, io.netty.buffer.PoolChunk.runLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int subpageIdx(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.buffer.PoolChunk.maxSubpageAllocs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int memoryMapIdx(long arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int bitmapIdx(long arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int chunkSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PoolChunk.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int freeBytes() {
        // Байткод инструкций: 19
        // Доступ к полям: io.netty.buffer.PoolChunk.arena, io.netty.buffer.PoolChunk.freeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 52
        // Строковые константы: "Chunk(", ": ", "%, "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.System.identityHashCode, java.lang.Integer.toHexString, io.netty.buffer.PoolChunk.usage и другие...
        // Доступ к полям: io.netty.buffer.PoolChunk.arena, io.netty.buffer.PoolChunk.freeBytes, io.netty.buffer.PoolChunk.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void destroy() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.PoolArena.destroyChunk
        // Доступ к полям: io.netty.buffer.PoolChunk.arena
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
