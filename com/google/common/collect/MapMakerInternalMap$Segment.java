package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MapMakerInternalMap$Segment.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class MapMakerInternalMap$Segment extends java.util.concurrent.locks.ReentrantLock {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.MapMakerInternalMap map;
    volatile int count;
    int modCount;
    int threshold;
    volatile java.util.concurrent.atomic.AtomicReferenceArray table;
    final int maxSegmentSize;
    final java.util.concurrent.atomic.AtomicInteger readCount;

    // ========== МЕТОДЫ ==========

    MapMakerInternalMap$Segment(com.google.common.collect.MapMakerInternalMap arg0, int arg1, int arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.<init>, java.util.concurrent.atomic.AtomicInteger.<init>, com.google.common.collect.MapMakerInternalMap$Segment.newEntryArray, com.google.common.collect.MapMakerInternalMap$Segment.initTable
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.readCount, com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap$Segment.maxSegmentSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.google.common.collect.MapMakerInternalMap$Segment self();

    void maybeDrainReferenceQueues() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void maybeClearReferenceQueues() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setValue(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.self, com.google.common.collect.MapMakerInternalMap$InternalEntryHelper.setValue
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap.entryHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.MapMakerInternalMap$InternalEntry copyEntry(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0, com.google.common.collect.MapMakerInternalMap$InternalEntry arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.self, com.google.common.collect.MapMakerInternalMap$InternalEntryHelper.copy
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap.entryHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.concurrent.atomic.AtomicReferenceArray newEntryArray(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void initTable(java.util.concurrent.atomic.AtomicReferenceArray arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.length
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.threshold, com.google.common.collect.MapMakerInternalMap$Segment.maxSegmentSize, com.google.common.collect.MapMakerInternalMap$Segment.table
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.google.common.collect.MapMakerInternalMap$InternalEntry castForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0);

    java.lang.ref.ReferenceQueue getKeyReferenceQueueForTesting() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.ref.ReferenceQueue getValueReferenceQueueForTesting() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMakerInternalMap$WeakValueReference getWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMakerInternalMap$WeakValueReference newWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0, com.google.common.collect.MapMakerInternalMap$WeakValueReference arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setTableEntryForTesting(int arg0, com.google.common.collect.MapMakerInternalMap$InternalEntry arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.castForTesting, java.util.concurrent.atomic.AtomicReferenceArray.set
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.table
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.MapMakerInternalMap$InternalEntry copyForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0, com.google.common.collect.MapMakerInternalMap$InternalEntry arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.self, com.google.common.collect.MapMakerInternalMap$Segment.castForTesting, com.google.common.collect.MapMakerInternalMap$InternalEntryHelper.copy
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap.entryHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setValueForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0, java.lang.Object arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.self, com.google.common.collect.MapMakerInternalMap$Segment.castForTesting, com.google.common.collect.MapMakerInternalMap$InternalEntryHelper.setValue
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap.entryHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.MapMakerInternalMap$InternalEntry newEntryForTesting(java.lang.Object arg0, int arg1, com.google.common.collect.MapMakerInternalMap$InternalEntry arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.self, com.google.common.collect.MapMakerInternalMap$Segment.castForTesting, com.google.common.collect.MapMakerInternalMap$InternalEntryHelper.newEntry
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap.entryHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean removeTableEntryForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.castForTesting, com.google.common.collect.MapMakerInternalMap$Segment.removeEntryForTesting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.collect.MapMakerInternalMap$InternalEntry removeFromChainForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0, com.google.common.collect.MapMakerInternalMap$InternalEntry arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.castForTesting, com.google.common.collect.MapMakerInternalMap$Segment.removeFromChain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getLiveValueForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.castForTesting, com.google.common.collect.MapMakerInternalMap$Segment.getLiveValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void tryDrainReferenceQueues() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.tryLock, com.google.common.collect.MapMakerInternalMap$Segment.maybeDrainReferenceQueues, com.google.common.collect.MapMakerInternalMap$Segment.unlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void drainKeyReferenceQueue(java.lang.ref.ReferenceQueue arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll, com.google.common.collect.MapMakerInternalMap.reclaimKey
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void drainValueReferenceQueue(java.lang.ref.ReferenceQueue arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll, com.google.common.collect.MapMakerInternalMap.reclaimValue
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void clearReferenceQueue(java.lang.ref.ReferenceQueue arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.MapMakerInternalMap$InternalEntry getFirst(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.table
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMakerInternalMap$InternalEntry getEntry(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.getFirst, com.google.common.collect.MapMakerInternalMap$InternalEntry.getHash, com.google.common.collect.MapMakerInternalMap$InternalEntry.getKey, com.google.common.collect.MapMakerInternalMap$Segment.tryDrainReferenceQueues, com.google.common.base.Equivalence.equivalent
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMakerInternalMap$InternalEntry getLiveEntry(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.getEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object get(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.getLiveEntry, com.google.common.collect.MapMakerInternalMap$Segment.postReadCleanup, com.google.common.collect.MapMakerInternalMap$InternalEntry.getValue, com.google.common.collect.MapMakerInternalMap$Segment.tryDrainReferenceQueues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean containsKey(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.getLiveEntry, com.google.common.collect.MapMakerInternalMap$InternalEntry.getValue, com.google.common.collect.MapMakerInternalMap$Segment.postReadCleanup
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.collect.MapMakerInternalMap$Segment.getLiveValue, com.google.common.collect.MapMakerInternalMap.valueEquivalence, com.google.common.base.Equivalence.equivalent и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.table, com.google.common.collect.MapMakerInternalMap$Segment.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.Object put(java.lang.Object arg0, int arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 161
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.lock, com.google.common.collect.MapMakerInternalMap$Segment.preWriteCleanup, com.google.common.collect.MapMakerInternalMap$Segment.expand, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.threshold, com.google.common.collect.MapMakerInternalMap$Segment.table, com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void expand() {
        // Байткод инструкций: 139
        // Числовые константы: 1073741824
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.length, com.google.common.collect.MapMakerInternalMap$Segment.newEntryArray, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.collect.MapMakerInternalMap$InternalEntry.getNext, com.google.common.collect.MapMakerInternalMap$InternalEntry.getHash и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.table, com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean replace(java.lang.Object arg0, int arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 138
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.lock, com.google.common.collect.MapMakerInternalMap$Segment.preWriteCleanup, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.collect.MapMakerInternalMap$InternalEntry.getKey и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.table, com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap.keyEquivalence, com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.Object replace(java.lang.Object arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 123
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.lock, com.google.common.collect.MapMakerInternalMap$Segment.preWriteCleanup, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.collect.MapMakerInternalMap$InternalEntry.getKey и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.table, com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap.keyEquivalence, com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 116
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.lock, com.google.common.collect.MapMakerInternalMap$Segment.preWriteCleanup, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.collect.MapMakerInternalMap$InternalEntry.getKey и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.table, com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap.keyEquivalence, com.google.common.collect.MapMakerInternalMap$Segment.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean remove(java.lang.Object arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 125
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.lock, com.google.common.collect.MapMakerInternalMap$Segment.preWriteCleanup, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.collect.MapMakerInternalMap$InternalEntry.getKey и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.table, com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap.keyEquivalence, com.google.common.collect.MapMakerInternalMap$Segment.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void clear() {
        // Байткод инструкций: 50
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.lock, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.set, com.google.common.collect.MapMakerInternalMap$Segment.maybeClearReferenceQueues, java.util.concurrent.atomic.AtomicInteger.set
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.table, com.google.common.collect.MapMakerInternalMap$Segment.readCount, com.google.common.collect.MapMakerInternalMap$Segment.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.MapMakerInternalMap$InternalEntry removeFromChain(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0, com.google.common.collect.MapMakerInternalMap$InternalEntry arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntry.getNext, com.google.common.collect.MapMakerInternalMap$Segment.copyEntry
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean reclaimKey(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0, int arg1) {
        // Байткод инструкций: 81
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.lock, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.collect.MapMakerInternalMap$Segment.removeFromChain, java.util.concurrent.atomic.AtomicReferenceArray.set и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.table, com.google.common.collect.MapMakerInternalMap$Segment.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean reclaimValue(java.lang.Object arg0, int arg1, com.google.common.collect.MapMakerInternalMap$WeakValueReference arg2) {
        // Байткод инструкций: 109
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.lock, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.collect.MapMakerInternalMap$InternalEntry.getKey, com.google.common.collect.MapMakerInternalMap$InternalEntry.getHash и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.table, com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap.keyEquivalence, com.google.common.collect.MapMakerInternalMap$Segment.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean clearValueForTesting(java.lang.Object arg0, int arg1, com.google.common.collect.MapMakerInternalMap$WeakValueReference arg2) {
        // Байткод инструкций: 90
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.lock, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.collect.MapMakerInternalMap$InternalEntry.getKey, com.google.common.collect.MapMakerInternalMap$InternalEntry.getHash и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.table, com.google.common.collect.MapMakerInternalMap$Segment.map, com.google.common.collect.MapMakerInternalMap.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean removeEntryForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntry.getHash, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.collect.MapMakerInternalMap$Segment.removeFromChain, java.util.concurrent.atomic.AtomicReferenceArray.set и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.table, com.google.common.collect.MapMakerInternalMap$Segment.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isCollected(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.Object getLiveValue(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntry.getKey, com.google.common.collect.MapMakerInternalMap$Segment.tryDrainReferenceQueues, com.google.common.collect.MapMakerInternalMap$InternalEntry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void postReadCleanup() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.incrementAndGet, com.google.common.collect.MapMakerInternalMap$Segment.runCleanup
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.readCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void preWriteCleanup() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.runLockedCleanup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void runCleanup() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.runLockedCleanup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void runLockedCleanup() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.tryLock, com.google.common.collect.MapMakerInternalMap$Segment.maybeDrainReferenceQueues, java.util.concurrent.atomic.AtomicInteger.set, com.google.common.collect.MapMakerInternalMap$Segment.unlock
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Segment.readCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
