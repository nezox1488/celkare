package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/MemoryManage$DebugAllocator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class MemoryManage$DebugAllocator implements org.lwjgl.system.MemoryUtil$MemoryAllocator {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.ConcurrentMap ALLOCATIONS;
    private static final java.util.concurrent.ConcurrentMap THREADS;
    private final org.lwjgl.system.MemoryUtil$MemoryAllocator allocator;
    private final long[] callbacks;

    // ========== МЕТОДЫ ==========

    MemoryManage$DebugAllocator(org.lwjgl.system.MemoryUtil$MemoryAllocator arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: java.lang.Object.<init>, org.lwjgl.system.MemoryManage$DebugAllocator$1.<init>, org.lwjgl.system.MemoryManage$DebugAllocator$1.address, org.lwjgl.system.MemoryManage$DebugAllocator$2.<init>, org.lwjgl.system.MemoryManage$DebugAllocator$2.address и другие...
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.allocator, org.lwjgl.system.MemoryManage$DebugAllocator.callbacks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getMalloc() {
        // Байткод инструкций: 5
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.callbacks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getCalloc() {
        // Байткод инструкций: 5
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.callbacks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getRealloc() {
        // Байткод инструкций: 5
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.callbacks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getFree() {
        // Байткод инструкций: 5
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.callbacks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAlignedAlloc() {
        // Байткод инструкций: 5
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.callbacks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAlignedFree() {
        // Байткод инструкций: 5
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.callbacks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long malloc(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil$MemoryAllocator.malloc, org.lwjgl.system.MemoryManage$DebugAllocator.track
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long calloc(long arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.lwjgl.system.MemoryUtil$MemoryAllocator.calloc, org.lwjgl.system.MemoryManage$DebugAllocator.track
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long realloc(long arg0, long arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: org.lwjgl.system.MemoryManage$DebugAllocator.untrack, org.lwjgl.system.MemoryUtil$MemoryAllocator.realloc, org.lwjgl.system.MemoryManage$DebugAllocator.track
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void free(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryManage$DebugAllocator.untrack, org.lwjgl.system.MemoryUtil$MemoryAllocator.free
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long aligned_alloc(long arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil$MemoryAllocator.aligned_alloc, org.lwjgl.system.MemoryManage$DebugAllocator.track
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void aligned_free(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryManage$DebugAllocator.untrack, org.lwjgl.system.MemoryUtil$MemoryAllocator.aligned_free
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long track(long arg0, long arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "The memory address specified i..."
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getId, java.lang.Long.valueOf, java.util.concurrent.ConcurrentMap.containsKey, java.lang.Thread.getName и другие...
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.THREADS, org.lwjgl.system.MemoryManage$DebugAllocator.ALLOCATIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long untrack(long arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "The memory address specified i..."
        // Вызовы методов: java.lang.Long.valueOf, java.util.concurrent.ConcurrentMap.remove, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Long.toHexString
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.ALLOCATIONS, org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static void report(org.lwjgl.system.MemoryUtil$MemoryAllocationReport arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.concurrent.ConcurrentMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.ALLOCATIONS, org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.size, org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.threadId, org.lwjgl.system.MemoryManage$DebugAllocator.THREADS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void aggregate(java.lang.Object arg0, long arg1, java.util.Map arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.computeIfAbsent, java.util.concurrent.atomic.AtomicLong.get, java.util.concurrent.atomic.AtomicLong.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void report(org.lwjgl.system.MemoryUtil$MemoryAllocationReport arg0, org.lwjgl.system.MemoryUtil$MemoryAllocationReport$Aggregate arg1, boolean arg2) {
        // Байткод инструкций: 393
        // Вызовы методов: org.lwjgl.system.MemoryUtil$MemoryAllocationReport$Aggregate.ordinal, java.util.HashMap.<init>, java.util.concurrent.ConcurrentMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.lwjgl.system.MemoryManage$1.$SwitchMap$org$lwjgl$system$MemoryUtil$MemoryAllocationReport$Aggregate, org.lwjgl.system.MemoryManage$DebugAllocator.ALLOCATIONS, org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.threadId, org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.size, org.lwjgl.system.MemoryManage$DebugAllocator.THREADS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.Map lambda$report$3(java.lang.Long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map lambda$report$2(java.lang.Long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.concurrent.atomic.AtomicLong lambda$aggregate$1(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$new$0() {
        // Байткод инструкций: 112
        // Строковые константы: "[LWJGL] %d bytes leaked, threa...", "	at %s\n"
        // Вызовы методов: org.lwjgl.system.Callback.free, java.util.concurrent.ConcurrentMap.isEmpty, java.util.concurrent.ConcurrentMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.lwjgl.system.MemoryManage$DebugAllocator.callbacks, org.lwjgl.system.MemoryManage$DebugAllocator.ALLOCATIONS, org.lwjgl.system.APIUtil.DEBUG_STREAM, org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.size, org.lwjgl.system.MemoryManage$DebugAllocator$Allocation.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
