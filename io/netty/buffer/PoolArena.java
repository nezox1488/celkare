package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/PoolArena.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class PoolArena implements io.netty.buffer.PoolArenaMetric {

    // ========== ПОЛЯ ==========
    static final boolean HAS_UNSAFE;
    static final int numTinySubpagePools = 32;
    final io.netty.buffer.PooledByteBufAllocator parent;
    private final int maxOrder;
    final int pageSize;
    final int pageShifts;
    final int chunkSize;
    final int subpageOverflowMask;
    final int numSmallSubpagePools;
    final int directMemoryCacheAlignment;
    final int directMemoryCacheAlignmentMask;
    private final io.netty.buffer.PoolSubpage[] tinySubpagePools;
    private final io.netty.buffer.PoolSubpage[] smallSubpagePools;
    private final io.netty.buffer.PoolChunkList q050;
    private final io.netty.buffer.PoolChunkList q025;
    private final io.netty.buffer.PoolChunkList q000;
    private final io.netty.buffer.PoolChunkList qInit;
    private final io.netty.buffer.PoolChunkList q075;
    private final io.netty.buffer.PoolChunkList q100;
    private final java.util.List chunkListMetrics;
    private long allocationsNormal;
    private final io.netty.util.internal.LongCounter allocationsTiny;
    private final io.netty.util.internal.LongCounter allocationsSmall;
    private final io.netty.util.internal.LongCounter allocationsHuge;
    private final io.netty.util.internal.LongCounter activeBytesHuge;
    private long deallocationsTiny;
    private long deallocationsSmall;
    private long deallocationsNormal;
    private final io.netty.util.internal.LongCounter deallocationsHuge;
    final java.util.concurrent.atomic.AtomicInteger numThreadCaches;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected PoolArena(io.netty.buffer.PooledByteBufAllocator arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 238
        // Числовые константы: 2147483647, -2147483648
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.PlatformDependent.newLongCounter, java.util.concurrent.atomic.AtomicInteger.<init>, io.netty.buffer.PoolArena.newSubpagePoolArray, io.netty.buffer.PoolArena.newSubpagePoolHead и другие...
        // Доступ к полям: io.netty.buffer.PoolArena.allocationsTiny, io.netty.buffer.PoolArena.allocationsSmall, io.netty.buffer.PoolArena.allocationsHuge, io.netty.buffer.PoolArena.activeBytesHuge, io.netty.buffer.PoolArena.deallocationsHuge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.buffer.PoolSubpage newSubpagePoolHead(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.PoolSubpage.<init>
        // Доступ к полям: io.netty.buffer.PoolSubpage.prev, io.netty.buffer.PoolSubpage.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.PoolSubpage[] newSubpagePoolArray(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract boolean isDirect();

    io.netty.buffer.PooledByteBuf allocate(io.netty.buffer.PoolThreadCache arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.PoolArena.newByteBuf, io.netty.buffer.PoolArena.allocate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int tinyIdx(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int smallIdx(int arg0) {
        // Байткод инструкций: 18
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean isTinyOrSmall(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.buffer.PoolArena.subpageOverflowMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isTiny(int arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void allocate(io.netty.buffer.PoolThreadCache arg0, io.netty.buffer.PooledByteBuf arg1, int arg2) {
        // Байткод инструкций: 192
        // Вызовы методов: io.netty.buffer.PoolArena.normalizeCapacity, io.netty.buffer.PoolArena.isTinyOrSmall, io.netty.buffer.PoolArena.isTiny, io.netty.buffer.PoolThreadCache.allocateTiny, io.netty.buffer.PoolArena.tinyIdx и другие...
        // Доступ к полям: io.netty.buffer.PoolArena.tinySubpagePools, io.netty.buffer.PoolArena.smallSubpagePools, io.netty.buffer.PoolSubpage.next, io.netty.buffer.PoolArena.$assertionsDisabled, io.netty.buffer.PoolSubpage.doNotDestroy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void allocateNormal(io.netty.buffer.PooledByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 74
        // Вызовы методов: io.netty.buffer.PoolChunkList.allocate, io.netty.buffer.PoolArena.newChunk, io.netty.buffer.PoolChunk.allocate, java.lang.AssertionError.<init>, io.netty.buffer.PoolChunk.initBuf и другие...
        // Доступ к полям: io.netty.buffer.PoolArena.q050, io.netty.buffer.PoolArena.q025, io.netty.buffer.PoolArena.q000, io.netty.buffer.PoolArena.qInit, io.netty.buffer.PoolArena.q075
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void incTinySmallAllocation(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.internal.LongCounter.increment
        // Доступ к полям: io.netty.buffer.PoolArena.allocationsTiny, io.netty.buffer.PoolArena.allocationsSmall
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void allocateHuge(io.netty.buffer.PooledByteBuf arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.PoolArena.newUnpooledChunk, io.netty.buffer.PoolChunk.chunkSize, io.netty.util.internal.LongCounter.add, io.netty.buffer.PooledByteBuf.initUnpooled, io.netty.util.internal.LongCounter.increment
        // Доступ к полям: io.netty.buffer.PoolArena.activeBytesHuge, io.netty.buffer.PoolArena.allocationsHuge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void free(io.netty.buffer.PoolChunk arg0, long arg1, int arg2, io.netty.buffer.PoolThreadCache arg3) {
        // Байткод инструкций: 43
        // Вызовы методов: io.netty.buffer.PoolChunk.chunkSize, io.netty.buffer.PoolArena.destroyChunk, io.netty.util.internal.LongCounter.add, io.netty.util.internal.LongCounter.increment, io.netty.buffer.PoolArena.sizeClass
        // Доступ к полям: io.netty.buffer.PoolChunk.unpooled, io.netty.buffer.PoolArena.activeBytesHuge, io.netty.buffer.PoolArena.deallocationsHuge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.buffer.PoolArena$SizeClass sizeClass(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.PoolArena.isTinyOrSmall, io.netty.buffer.PoolArena.isTiny
        // Доступ к полям: io.netty.buffer.PoolArena$SizeClass.Normal, io.netty.buffer.PoolArena$SizeClass.Tiny, io.netty.buffer.PoolArena$SizeClass.Small
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void freeChunk(io.netty.buffer.PoolChunk arg0, long arg1, io.netty.buffer.PoolArena$SizeClass arg2) {
        // Байткод инструкций: 71
        // Вызовы методов: io.netty.buffer.PoolArena$SizeClass.ordinal, java.lang.Error.<init>, io.netty.buffer.PoolChunkList.free, io.netty.buffer.PoolArena.destroyChunk и другие...
        // Доступ к полям: io.netty.buffer.PoolArena$1.$SwitchMap$io$netty$buffer$PoolArena$SizeClass, io.netty.buffer.PoolArena.deallocationsNormal, io.netty.buffer.PoolArena.deallocationsSmall, io.netty.buffer.PoolArena.deallocationsTiny, io.netty.buffer.PoolChunk.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.buffer.PoolSubpage findSubpagePoolHead(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.buffer.PoolArena.isTiny
        // Доступ к полям: io.netty.buffer.PoolArena.tinySubpagePools, io.netty.buffer.PoolArena.smallSubpagePools
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int normalizeCapacity(int arg0) {
        // Байткод инструкций: 116
        // Строковые константы: "capacity: ", " (expected: 0+)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.buffer.PoolArena.alignCapacity и другие...
        // Доступ к полям: io.netty.buffer.PoolArena.chunkSize, io.netty.buffer.PoolArena.directMemoryCacheAlignment, io.netty.buffer.PoolArena.$assertionsDisabled, io.netty.buffer.PoolArena.directMemoryCacheAlignmentMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int alignCapacity(int arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: io.netty.buffer.PoolArena.directMemoryCacheAlignmentMask, io.netty.buffer.PoolArena.directMemoryCacheAlignment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void reallocate(io.netty.buffer.PooledByteBuf arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 120
        // Строковые константы: "newCapacity: "
        // Вызовы методов: io.netty.buffer.PooledByteBuf.maxCapacity, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.buffer.PooledByteBuf.length, io.netty.buffer.PooledByteBuf.chunk, io.netty.buffer.PooledByteBuf.handle, io.netty.buffer.PooledByteBuf.memory, io.netty.buffer.PooledByteBuf.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int numThreadCaches() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get
        // Доступ к полям: io.netty.buffer.PoolArena.numThreadCaches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int numTinySubpages() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.buffer.PoolArena.tinySubpagePools
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int numSmallSubpages() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.buffer.PoolArena.smallSubpagePools
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int numChunkLists() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: io.netty.buffer.PoolArena.chunkListMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List tinySubpages() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PoolArena.subPageMetricList
        // Доступ к полям: io.netty.buffer.PoolArena.tinySubpagePools
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List smallSubpages() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.PoolArena.subPageMetricList
        // Доступ к полям: io.netty.buffer.PoolArena.smallSubpagePools
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List chunkLists() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PoolArena.chunkListMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List subPageMetricList(io.netty.buffer.PoolSubpage[] arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add
        // Доступ к полям: io.netty.buffer.PoolSubpage.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long numAllocations() {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.util.internal.LongCounter.value
        // Доступ к полям: io.netty.buffer.PoolArena.allocationsNormal, io.netty.buffer.PoolArena.allocationsTiny, io.netty.buffer.PoolArena.allocationsSmall, io.netty.buffer.PoolArena.allocationsHuge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long numTinyAllocations() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.LongCounter.value
        // Доступ к полям: io.netty.buffer.PoolArena.allocationsTiny
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long numSmallAllocations() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.LongCounter.value
        // Доступ к полям: io.netty.buffer.PoolArena.allocationsSmall
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized long numNormalAllocations() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PoolArena.allocationsNormal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long numDeallocations() {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.util.internal.LongCounter.value
        // Доступ к полям: io.netty.buffer.PoolArena.deallocationsTiny, io.netty.buffer.PoolArena.deallocationsSmall, io.netty.buffer.PoolArena.deallocationsNormal, io.netty.buffer.PoolArena.deallocationsHuge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized long numTinyDeallocations() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PoolArena.deallocationsTiny
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized long numSmallDeallocations() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PoolArena.deallocationsSmall
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized long numNormalDeallocations() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.PoolArena.deallocationsNormal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long numHugeAllocations() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.LongCounter.value
        // Доступ к полям: io.netty.buffer.PoolArena.allocationsHuge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long numHugeDeallocations() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.LongCounter.value
        // Доступ к полям: io.netty.buffer.PoolArena.deallocationsHuge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long numActiveAllocations() {
        // Байткод инструкций: 51
        // Вызовы методов: io.netty.util.internal.LongCounter.value, java.lang.Math.max и другие...
        // Доступ к полям: io.netty.buffer.PoolArena.allocationsTiny, io.netty.buffer.PoolArena.allocationsSmall, io.netty.buffer.PoolArena.allocationsHuge, io.netty.buffer.PoolArena.deallocationsHuge, io.netty.buffer.PoolArena.allocationsNormal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long numActiveTinyAllocations() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PoolArena.numTinyAllocations, io.netty.buffer.PoolArena.numTinyDeallocations, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long numActiveSmallAllocations() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PoolArena.numSmallAllocations, io.netty.buffer.PoolArena.numSmallDeallocations, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long numActiveNormalAllocations() {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Math.max
        // Доступ к полям: io.netty.buffer.PoolArena.allocationsNormal, io.netty.buffer.PoolArena.deallocationsNormal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long numActiveHugeAllocations() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.PoolArena.numHugeAllocations, io.netty.buffer.PoolArena.numHugeDeallocations, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long numActiveBytes() {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.util.internal.LongCounter.value, java.util.List.size, java.util.List.get, io.netty.buffer.PoolChunkListMetric.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: io.netty.buffer.PoolArena.activeBytesHuge, io.netty.buffer.PoolArena.chunkListMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected abstract io.netty.buffer.PoolChunk newChunk(int arg0, int arg1, int arg2, int arg3);

    protected abstract io.netty.buffer.PoolChunk newUnpooledChunk(int arg0);

    protected abstract io.netty.buffer.PooledByteBuf newByteBuf(int arg0);

    protected abstract void memoryCopy(java.lang.Object arg0, int arg1, java.lang.Object arg2, int arg3, int arg4);

    protected abstract void destroyChunk(io.netty.buffer.PoolChunk arg0);

    public synchronized java.lang.String toString() {
        // Байткод инструкций: 81
        // Строковые константы: "Chunk(s) at 0~25%:", "Chunk(s) at 0~50%:", "Chunk(s) at 25~75%:" и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.buffer.PoolArena.appendPoolSubPages, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE, io.netty.buffer.PoolArena.qInit, io.netty.buffer.PoolArena.q000, io.netty.buffer.PoolArena.q025, io.netty.buffer.PoolArena.q050
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void appendPoolSubPages(java.lang.StringBuilder arg0, io.netty.buffer.PoolSubpage[] arg1) {
        // Байткод инструкций: 45
        // Строковые константы: ": "
        // Вызовы методов: java.lang.StringBuilder.append
        // Доступ к полям: io.netty.buffer.PoolSubpage.next, io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void finalize() throws java.lang.Throwable {
        // Байткод инструкций: 91
        // Вызовы методов: java.lang.Object.finalize, io.netty.buffer.PoolArena.destroyPoolSubPages, io.netty.buffer.PoolArena.destroyPoolChunkLists и другие...
        // Доступ к полям: io.netty.buffer.PoolArena.smallSubpagePools, io.netty.buffer.PoolArena.tinySubpagePools, io.netty.buffer.PoolArena.qInit, io.netty.buffer.PoolArena.q000, io.netty.buffer.PoolArena.q025
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void destroyPoolSubPages(io.netty.buffer.PoolSubpage[] arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.PoolSubpage.destroy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void destroyPoolChunkLists(io.netty.buffer.PoolChunkList[] arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.buffer.PoolChunkList.destroy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
