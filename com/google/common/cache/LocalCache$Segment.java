package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$Segment.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LocalCache$Segment extends java.util.concurrent.locks.ReentrantLock {

    // ========== ПОЛЯ ==========
    final com.google.common.cache.LocalCache map;
    volatile int count;
    long totalWeight;
    int modCount;
    int threshold;
    volatile java.util.concurrent.atomic.AtomicReferenceArray table;
    final long maxSegmentWeight;
    final java.lang.ref.ReferenceQueue keyReferenceQueue;
    final java.lang.ref.ReferenceQueue valueReferenceQueue;
    final java.util.Queue recencyQueue;
    final java.util.concurrent.atomic.AtomicInteger readCount;
    final java.util.Queue writeQueue;
    final java.util.Queue accessQueue;
    final com.google.common.cache.AbstractCache$StatsCounter statsCounter;

    // ========== МЕТОДЫ ==========

    LocalCache$Segment(com.google.common.cache.LocalCache arg0, int arg1, long arg2, com.google.common.cache.AbstractCache$StatsCounter arg3) {
        // Байткод инструкций: 84
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.<init>, java.util.concurrent.atomic.AtomicInteger.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache$Segment.newEntryArray, com.google.common.cache.LocalCache$Segment.initTable и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.readCount, com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache$Segment.maxSegmentWeight, com.google.common.cache.LocalCache$Segment.statsCounter, com.google.common.cache.LocalCache$Segment.keyReferenceQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.concurrent.atomic.AtomicReferenceArray newEntryArray(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void initTable(java.util.concurrent.atomic.AtomicReferenceArray arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.length, com.google.common.cache.LocalCache.customWeigher
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.threshold, com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache$Segment.maxSegmentWeight, com.google.common.cache.LocalCache$Segment.table
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.cache.LocalCache$ReferenceEntry newEntry(java.lang.Object arg0, int arg1, com.google.common.cache.LocalCache$ReferenceEntry arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache$EntryFactory.newEntry
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.entryFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.LocalCache$ReferenceEntry copyEntry(com.google.common.cache.LocalCache$ReferenceEntry arg0, com.google.common.cache.LocalCache$ReferenceEntry arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getKey, com.google.common.cache.LocalCache$ReferenceEntry.getValueReference, com.google.common.cache.LocalCache$ValueReference.get, com.google.common.cache.LocalCache$ValueReference.isActive, com.google.common.cache.LocalCache$EntryFactory.copyEntry
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.entryFactory, com.google.common.cache.LocalCache$Segment.valueReferenceQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setValue(com.google.common.cache.LocalCache$ReferenceEntry arg0, java.lang.Object arg1, java.lang.Object arg2, long arg3) {
        // Байткод инструкций: 40
        // Строковые константы: "Weights must be non-negative"
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getValueReference, com.google.common.cache.Weigher.weigh, com.google.common.base.Preconditions.checkState, com.google.common.cache.LocalCache$Strength.referenceValue, com.google.common.cache.LocalCache$ReferenceEntry.setValueReference
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.weigher, com.google.common.cache.LocalCache.valueStrength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object get(java.lang.Object arg0, int arg1, com.google.common.cache.CacheLoader arg2) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 114
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache$Segment.getEntry, com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.getLiveValue, com.google.common.cache.LocalCache$Segment.recordRead и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$Segment.statsCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object lockedGetOrLoad(java.lang.Object arg0, int arg1, com.google.common.cache.CacheLoader arg2) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 226
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.lock, com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.preWriteCleanup, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object waitForLoadingValue(com.google.common.cache.LocalCache$ReferenceEntry arg0, java.lang.Object arg1, com.google.common.cache.LocalCache$ValueReference arg2) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 67
        // Строковые константы: "Recursive load of: %s", "CacheLoader returned null for ...", "."
        // Вызовы методов: com.google.common.cache.LocalCache$ValueReference.isLoading, java.lang.AssertionError.<init>, java.lang.Thread.holdsLock, com.google.common.base.Preconditions.checkState, com.google.common.cache.LocalCache$ValueReference.waitForValue и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$Segment.statsCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object compute(java.lang.Object arg0, int arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 214
        // Строковые константы: "impossible; Futures.immediateF..."
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.lock, com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.preWriteCleanup, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache.keyEquivalence, com.google.common.cache.RemovalCause.EXPIRED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object loadSync(java.lang.Object arg0, int arg1, com.google.common.cache.LocalCache$LoadingValueReference arg2, com.google.common.cache.CacheLoader arg3) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.cache.LocalCache$LoadingValueReference.loadFuture, com.google.common.cache.LocalCache$Segment.getAndRecordStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.util.concurrent.ListenableFuture loadAsync(java.lang.Object arg0, int arg1, com.google.common.cache.LocalCache$LoadingValueReference arg2, com.google.common.cache.CacheLoader arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.cache.LocalCache$LoadingValueReference.loadFuture, com.google.common.cache.LocalCache$Segment$1.<init>, com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.util.concurrent.ListenableFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getAndRecordStats(java.lang.Object arg0, int arg1, com.google.common.cache.LocalCache$LoadingValueReference arg2, com.google.common.util.concurrent.ListenableFuture arg3) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 73
        // Строковые константы: "CacheLoader returned null for ...", "."
        // Вызовы методов: com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.google.common.cache.CacheLoader$InvalidCacheLoadException.<init> и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.statsCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object scheduleRefresh(com.google.common.cache.LocalCache$ReferenceEntry arg0, java.lang.Object arg1, int arg2, java.lang.Object arg3, long arg4, com.google.common.cache.CacheLoader arg5) {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.cache.LocalCache.refreshes, com.google.common.cache.LocalCache$ReferenceEntry.getWriteTime, com.google.common.cache.LocalCache$ReferenceEntry.getValueReference, com.google.common.cache.LocalCache$ValueReference.isLoading, com.google.common.cache.LocalCache$Segment.refresh
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.refreshNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object refresh(java.lang.Object arg0, int arg1, com.google.common.cache.CacheLoader arg2, boolean arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.insertLoadingValueReference, com.google.common.cache.LocalCache$Segment.loadAsync, com.google.common.util.concurrent.ListenableFuture.isDone, com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.LocalCache$LoadingValueReference insertLoadingValueReference(java.lang.Object arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 147
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.lock, com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.preWriteCleanup, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache.keyEquivalence, com.google.common.cache.LocalCache.refreshNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void tryDrainReferenceQueues() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.tryLock, com.google.common.cache.LocalCache$Segment.drainReferenceQueues, com.google.common.cache.LocalCache$Segment.unlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void drainReferenceQueues() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.cache.LocalCache.usesKeyReferences, com.google.common.cache.LocalCache$Segment.drainKeyReferenceQueue, com.google.common.cache.LocalCache.usesValueReferences, com.google.common.cache.LocalCache$Segment.drainValueReferenceQueue
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void drainKeyReferenceQueue() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll, com.google.common.cache.LocalCache.reclaimKey
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.keyReferenceQueue, com.google.common.cache.LocalCache$Segment.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void drainValueReferenceQueue() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll, com.google.common.cache.LocalCache.reclaimValue
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.valueReferenceQueue, com.google.common.cache.LocalCache$Segment.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void clearReferenceQueues() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.cache.LocalCache.usesKeyReferences, com.google.common.cache.LocalCache$Segment.clearKeyReferenceQueue, com.google.common.cache.LocalCache.usesValueReferences, com.google.common.cache.LocalCache$Segment.clearValueReferenceQueue
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void clearKeyReferenceQueue() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.keyReferenceQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void clearValueReferenceQueue() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.valueReferenceQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void recordRead(com.google.common.cache.LocalCache$ReferenceEntry arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.cache.LocalCache.recordsAccess, com.google.common.cache.LocalCache$ReferenceEntry.setAccessTime, java.util.Queue.add
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache$Segment.recencyQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void recordLockedRead(com.google.common.cache.LocalCache$ReferenceEntry arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.cache.LocalCache.recordsAccess, com.google.common.cache.LocalCache$ReferenceEntry.setAccessTime, java.util.Queue.add
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache$Segment.accessQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void recordWrite(com.google.common.cache.LocalCache$ReferenceEntry arg0, int arg1, long arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.drainRecencyQueue, com.google.common.cache.LocalCache.recordsAccess, com.google.common.cache.LocalCache$ReferenceEntry.setAccessTime, com.google.common.cache.LocalCache.recordsWrite, com.google.common.cache.LocalCache$ReferenceEntry.setWriteTime
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.totalWeight, com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache$Segment.accessQueue, com.google.common.cache.LocalCache$Segment.writeQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void drainRecencyQueue() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Queue.poll, java.util.Queue.contains, java.util.Queue.add
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.recencyQueue, com.google.common.cache.LocalCache$Segment.accessQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void tryExpireEntries(long arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.tryLock, com.google.common.cache.LocalCache$Segment.expireEntries, com.google.common.cache.LocalCache$Segment.unlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void expireEntries(long arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.drainRecencyQueue, java.util.Queue.peek, com.google.common.cache.LocalCache.isExpired, com.google.common.cache.LocalCache$ReferenceEntry.getHash, com.google.common.cache.LocalCache$Segment.removeEntry и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.writeQueue, com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.RemovalCause.EXPIRED, com.google.common.cache.LocalCache$Segment.accessQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void enqueueNotification(java.lang.Object arg0, int arg1, java.lang.Object arg2, int arg3, com.google.common.cache.RemovalCause arg4) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.common.cache.RemovalCause.wasEvicted, com.google.common.cache.AbstractCache$StatsCounter.recordEviction, com.google.common.cache.RemovalNotification.create, java.util.Queue.offer
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.totalWeight, com.google.common.cache.LocalCache$Segment.statsCounter, com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.removalNotificationQueue, com.google.common.cache.LocalCache.DISCARDING_QUEUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void evictEntries(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: com.google.common.cache.LocalCache.evictsBySize, com.google.common.cache.LocalCache$Segment.drainRecencyQueue, com.google.common.cache.LocalCache$ReferenceEntry.getValueReference, com.google.common.cache.LocalCache$ValueReference.getWeight, com.google.common.cache.LocalCache$ReferenceEntry.getHash и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache$Segment.maxSegmentWeight, com.google.common.cache.RemovalCause.SIZE, com.google.common.cache.LocalCache$Segment.totalWeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.cache.LocalCache$ReferenceEntry getNextEvictable() {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.Queue.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.cache.LocalCache$ReferenceEntry.getValueReference, com.google.common.cache.LocalCache$ValueReference.getWeight
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.accessQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.LocalCache$ReferenceEntry getFirst(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.table
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.LocalCache$ReferenceEntry getEntry(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.getFirst, com.google.common.cache.LocalCache$ReferenceEntry.getHash, com.google.common.cache.LocalCache$ReferenceEntry.getKey, com.google.common.cache.LocalCache$Segment.tryDrainReferenceQueues, com.google.common.base.Equivalence.equivalent
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.LocalCache$ReferenceEntry getLiveEntry(java.lang.Object arg0, int arg1, long arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.getEntry, com.google.common.cache.LocalCache.isExpired, com.google.common.cache.LocalCache$Segment.tryExpireEntries
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getLiveValue(com.google.common.cache.LocalCache$ReferenceEntry arg0, long arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getKey, com.google.common.cache.LocalCache$Segment.tryDrainReferenceQueues, com.google.common.cache.LocalCache$ReferenceEntry.getValueReference, com.google.common.cache.LocalCache$ValueReference.get, com.google.common.cache.LocalCache.isExpired
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object get(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.getLiveEntry, com.google.common.cache.LocalCache$Segment.postReadCleanup, com.google.common.cache.LocalCache$ReferenceEntry.getValueReference, com.google.common.cache.LocalCache$ValueReference.get и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache.defaultLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean containsKey(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.getLiveEntry, com.google.common.cache.LocalCache$Segment.postReadCleanup, com.google.common.cache.LocalCache$ReferenceEntry.getValueReference, com.google.common.cache.LocalCache$ValueReference.get и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: com.google.common.base.Ticker.read, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.cache.LocalCache$Segment.getLiveValue, com.google.common.base.Equivalence.equivalent и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache.valueEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.Object put(java.lang.Object arg0, int arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 233
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.lock, com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.preWriteCleanup, com.google.common.cache.LocalCache$Segment.expand, java.util.concurrent.atomic.AtomicReferenceArray.length и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.threshold, com.google.common.cache.LocalCache$Segment.table
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void expand() {
        // Байткод инструкций: 142
        // Числовые константы: 1073741824
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.length, com.google.common.cache.LocalCache$Segment.newEntryArray, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.cache.LocalCache$ReferenceEntry.getNext, com.google.common.cache.LocalCache$ReferenceEntry.getHash и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean replace(java.lang.Object arg0, int arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 179
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.lock, com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.preWriteCleanup, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache.keyEquivalence, com.google.common.cache.LocalCache$Segment.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.Object replace(java.lang.Object arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 158
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.lock, com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.preWriteCleanup, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache.keyEquivalence, com.google.common.cache.LocalCache$Segment.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 142
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.lock, com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.preWriteCleanup, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean storeLoadedValue(java.lang.Object arg0, int arg1, com.google.common.cache.LocalCache$LoadingValueReference arg2, java.lang.Object arg3) {
        // Байткод инструкций: 196
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.lock, com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.preWriteCleanup, com.google.common.cache.LocalCache$Segment.expand, java.util.concurrent.atomic.AtomicReferenceArray.length и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.threshold, com.google.common.cache.LocalCache$Segment.table
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean remove(java.lang.Object arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 156
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.lock, com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.preWriteCleanup, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void clear() {
        // Байткод инструкций: 125
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.lock, com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.preWriteCleanup, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.RemovalCause.COLLECTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.cache.LocalCache$ReferenceEntry removeValueFromChain(com.google.common.cache.LocalCache$ReferenceEntry arg0, com.google.common.cache.LocalCache$ReferenceEntry arg1, java.lang.Object arg2, int arg3, java.lang.Object arg4, com.google.common.cache.LocalCache$ValueReference arg5, com.google.common.cache.RemovalCause arg6) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.common.cache.LocalCache$ValueReference.getWeight, com.google.common.cache.LocalCache$Segment.enqueueNotification, java.util.Queue.remove, com.google.common.cache.LocalCache$ValueReference.isLoading, com.google.common.cache.LocalCache$ValueReference.notifyNewValue
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.writeQueue, com.google.common.cache.LocalCache$Segment.accessQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.LocalCache$ReferenceEntry removeEntryFromChain(com.google.common.cache.LocalCache$ReferenceEntry arg0, com.google.common.cache.LocalCache$ReferenceEntry arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getNext, com.google.common.cache.LocalCache$Segment.copyEntry, com.google.common.cache.LocalCache$Segment.removeCollectedEntry
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void removeCollectedEntry(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getKey, com.google.common.cache.LocalCache$ReferenceEntry.getHash, com.google.common.cache.LocalCache$ReferenceEntry.getValueReference, com.google.common.cache.LocalCache$ValueReference.get, com.google.common.cache.LocalCache$ValueReference.getWeight
        // Доступ к полям: com.google.common.cache.RemovalCause.COLLECTED, com.google.common.cache.LocalCache$Segment.writeQueue, com.google.common.cache.LocalCache$Segment.accessQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean reclaimKey(com.google.common.cache.LocalCache$ReferenceEntry arg0, int arg1) {
        // Байткод инструкций: 96
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.lock, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.cache.LocalCache$ReferenceEntry.getKey, com.google.common.cache.LocalCache$ReferenceEntry.getValueReference и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache$Segment.modCount, com.google.common.cache.RemovalCause.COLLECTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean reclaimValue(java.lang.Object arg0, int arg1, com.google.common.cache.LocalCache$ValueReference arg2) {
        // Байткод инструкций: 138
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.lock, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.cache.LocalCache$ReferenceEntry.getKey, com.google.common.cache.LocalCache$ReferenceEntry.getHash и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.keyEquivalence, com.google.common.cache.LocalCache$Segment.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean removeLoadingValue(java.lang.Object arg0, int arg1, com.google.common.cache.LocalCache$LoadingValueReference arg2) {
        // Байткод инструкций: 107
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.lock, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.cache.LocalCache$ReferenceEntry.getKey, com.google.common.cache.LocalCache$ReferenceEntry.getHash и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean removeEntry(com.google.common.cache.LocalCache$ReferenceEntry arg0, int arg1, com.google.common.cache.RemovalCause arg2) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.cache.LocalCache$ReferenceEntry.getKey, com.google.common.cache.LocalCache$ReferenceEntry.getValueReference, com.google.common.cache.LocalCache$ValueReference.get и другие...
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache$Segment.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void postReadCleanup() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.incrementAndGet, com.google.common.cache.LocalCache$Segment.cleanUp
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.readCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void preWriteCleanup(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.runLockedCleanup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void postWriteCleanup() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.runUnlockedCleanup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void cleanUp() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.Ticker.read, com.google.common.cache.LocalCache$Segment.runLockedCleanup, com.google.common.cache.LocalCache$Segment.runUnlockedCleanup
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map, com.google.common.cache.LocalCache.ticker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void runLockedCleanup(long arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.tryLock, com.google.common.cache.LocalCache$Segment.drainReferenceQueues, com.google.common.cache.LocalCache$Segment.expireEntries, java.util.concurrent.atomic.AtomicInteger.set, com.google.common.cache.LocalCache$Segment.unlock
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.readCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void runUnlockedCleanup() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.isHeldByCurrentThread, com.google.common.cache.LocalCache.processPendingNotifications
        // Доступ к полям: com.google.common.cache.LocalCache$Segment.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
