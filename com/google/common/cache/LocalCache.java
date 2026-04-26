package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LocalCache extends java.util.AbstractMap implements java.util.concurrent.ConcurrentMap {

    // ========== ПОЛЯ ==========
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_THRESHOLD = 63;
    static final int DRAIN_MAX = 16;
    static final java.util.logging.Logger logger;
    final int segmentMask;
    final int segmentShift;
    final com.google.common.cache.LocalCache$Segment[] segments;
    final int concurrencyLevel;
    final com.google.common.base.Equivalence keyEquivalence;
    final com.google.common.base.Equivalence valueEquivalence;
    final com.google.common.cache.LocalCache$Strength keyStrength;
    final com.google.common.cache.LocalCache$Strength valueStrength;
    final long maxWeight;
    final com.google.common.cache.Weigher weigher;
    final long expireAfterAccessNanos;
    final long expireAfterWriteNanos;
    final long refreshNanos;
    final java.util.Queue removalNotificationQueue;
    final com.google.common.cache.RemovalListener removalListener;
    final com.google.common.base.Ticker ticker;
    final com.google.common.cache.LocalCache$EntryFactory entryFactory;
    final com.google.common.cache.AbstractCache$StatsCounter globalStatsCounter;
    final com.google.common.cache.CacheLoader defaultLoader;
    static final com.google.common.cache.LocalCache$ValueReference UNSET;
    static final java.util.Queue DISCARDING_QUEUE;
    java.util.Set keySet;
    java.util.Collection values;
    java.util.Set entrySet;

    // ========== МЕТОДЫ ==========

    LocalCache(com.google.common.cache.CacheBuilder arg0, com.google.common.cache.CacheLoader arg1) {
        // Байткод инструкций: 245
        // Числовые константы: 65536, 1073741824, -1
        // Вызовы методов: java.util.AbstractMap.<init>, com.google.common.cache.CacheBuilder.getConcurrencyLevel, java.lang.Math.min, com.google.common.cache.CacheBuilder.getKeyStrength, com.google.common.cache.CacheBuilder.getValueStrength и другие...
        // Доступ к полям: com.google.common.cache.LocalCache.concurrencyLevel, com.google.common.cache.LocalCache.keyStrength, com.google.common.cache.LocalCache.valueStrength, com.google.common.cache.LocalCache.keyEquivalence, com.google.common.cache.LocalCache.valueEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean evictsBySize() {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.cache.LocalCache.maxWeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean customWeigher() {
        // Байткод инструкций: 10
        // Доступ к полям: com.google.common.cache.LocalCache.weigher, com.google.common.cache.CacheBuilder$OneWeigher.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean expires() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.cache.LocalCache.expiresAfterWrite, com.google.common.cache.LocalCache.expiresAfterAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean expiresAfterWrite() {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.cache.LocalCache.expireAfterWriteNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean expiresAfterAccess() {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.cache.LocalCache.expireAfterAccessNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean refreshes() {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.cache.LocalCache.refreshNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean usesAccessQueue() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.cache.LocalCache.expiresAfterAccess, com.google.common.cache.LocalCache.evictsBySize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean usesWriteQueue() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.LocalCache.expiresAfterWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean recordsWrite() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.cache.LocalCache.expiresAfterWrite, com.google.common.cache.LocalCache.refreshes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean recordsAccess() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.LocalCache.expiresAfterAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean recordsTime() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.cache.LocalCache.recordsWrite, com.google.common.cache.LocalCache.recordsAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean usesWriteEntries() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.cache.LocalCache.usesWriteQueue, com.google.common.cache.LocalCache.recordsWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean usesAccessEntries() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.cache.LocalCache.usesAccessQueue, com.google.common.cache.LocalCache.recordsAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean usesKeyReferences() {
        // Байткод инструкций: 10
        // Доступ к полям: com.google.common.cache.LocalCache.keyStrength, com.google.common.cache.LocalCache$Strength.STRONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean usesValueReferences() {
        // Байткод инструкций: 10
        // Доступ к полям: com.google.common.cache.LocalCache.valueStrength, com.google.common.cache.LocalCache$Strength.STRONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.google.common.cache.LocalCache$ValueReference unset() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.cache.LocalCache.UNSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.cache.LocalCache$ReferenceEntry nullEntry() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.cache.LocalCache$NullEntry.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Queue discardingQueue() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.cache.LocalCache.DISCARDING_QUEUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int rehash(int arg0) {
        // Байткод инструкций: 42
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.google.common.cache.LocalCache$ReferenceEntry newEntry(java.lang.Object arg0, int arg1, com.google.common.cache.LocalCache$ReferenceEntry arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.lock, com.google.common.cache.LocalCache$Segment.newEntry, com.google.common.cache.LocalCache$Segment.unlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.LocalCache$ReferenceEntry copyEntry(com.google.common.cache.LocalCache$ReferenceEntry arg0, com.google.common.cache.LocalCache$ReferenceEntry arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getHash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.copyEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.LocalCache$ValueReference newValueReference(com.google.common.cache.LocalCache$ReferenceEntry arg0, java.lang.Object arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getHash, com.google.common.cache.LocalCache.segmentFor, com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache$Strength.referenceValue
        // Доступ к полям: com.google.common.cache.LocalCache.valueStrength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int hash(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Equivalence.hash, com.google.common.cache.LocalCache.rehash
        // Доступ к полям: com.google.common.cache.LocalCache.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void reclaimValue(com.google.common.cache.LocalCache$ValueReference arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.cache.LocalCache$ValueReference.getEntry, com.google.common.cache.LocalCache$ReferenceEntry.getHash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$ReferenceEntry.getKey, com.google.common.cache.LocalCache$Segment.reclaimValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reclaimKey(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getHash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.reclaimKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isLive(com.google.common.cache.LocalCache$ReferenceEntry arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getHash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.getLiveValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.cache.LocalCache$Segment segmentFor(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.cache.LocalCache.segments, com.google.common.cache.LocalCache.segmentShift, com.google.common.cache.LocalCache.segmentMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.LocalCache$Segment createSegment(int arg0, long arg1, com.google.common.cache.AbstractCache$StatsCounter arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getLiveValue(com.google.common.cache.LocalCache$ReferenceEntry arg0, long arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.getKey, com.google.common.cache.LocalCache$ReferenceEntry.getValueReference, com.google.common.cache.LocalCache$ValueReference.get, com.google.common.cache.LocalCache.isExpired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isExpired(com.google.common.cache.LocalCache$ReferenceEntry arg0, long arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.expiresAfterAccess, com.google.common.cache.LocalCache$ReferenceEntry.getAccessTime, com.google.common.cache.LocalCache.expiresAfterWrite, com.google.common.cache.LocalCache$ReferenceEntry.getWriteTime
        // Доступ к полям: com.google.common.cache.LocalCache.expireAfterAccessNanos, com.google.common.cache.LocalCache.expireAfterWriteNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void connectAccessOrder(com.google.common.cache.LocalCache$ReferenceEntry arg0, com.google.common.cache.LocalCache$ReferenceEntry arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.setNextInAccessQueue, com.google.common.cache.LocalCache$ReferenceEntry.setPreviousInAccessQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void nullifyAccessOrder(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.cache.LocalCache.nullEntry, com.google.common.cache.LocalCache$ReferenceEntry.setNextInAccessQueue, com.google.common.cache.LocalCache$ReferenceEntry.setPreviousInAccessQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void connectWriteOrder(com.google.common.cache.LocalCache$ReferenceEntry arg0, com.google.common.cache.LocalCache$ReferenceEntry arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.cache.LocalCache$ReferenceEntry.setNextInWriteQueue, com.google.common.cache.LocalCache$ReferenceEntry.setPreviousInWriteQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void nullifyWriteOrder(com.google.common.cache.LocalCache$ReferenceEntry arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.cache.LocalCache.nullEntry, com.google.common.cache.LocalCache$ReferenceEntry.setNextInWriteQueue, com.google.common.cache.LocalCache$ReferenceEntry.setPreviousInWriteQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void processPendingNotifications() {
        // Байткод инструкций: 25
        // Строковые константы: "Exception thrown by removal li..."
        // Вызовы методов: java.util.Queue.poll, com.google.common.cache.RemovalListener.onRemoval, java.util.logging.Logger.log
        // Доступ к полям: com.google.common.cache.LocalCache.removalNotificationQueue, com.google.common.cache.LocalCache.removalListener, com.google.common.cache.LocalCache.logger, java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final com.google.common.cache.LocalCache$Segment[] newSegmentArray(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void cleanUp() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.cleanUp
        // Доступ к полям: com.google.common.cache.LocalCache.segments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 70
        // Доступ к полям: com.google.common.cache.LocalCache.segments, com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    long longSize() {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Math.max
        // Доступ к полям: com.google.common.cache.LocalCache.segments, com.google.common.cache.LocalCache$Segment.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LocalCache.longSize, com.google.common.primitives.Ints.saturatedCast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.cache.LocalCache.hash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getIfPresent(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.hash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.get, com.google.common.cache.AbstractCache$StatsCounter.recordMisses
        // Доступ к полям: com.google.common.cache.LocalCache.globalStatsCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.cache.LocalCache.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object get(java.lang.Object arg0, com.google.common.cache.CacheLoader arg1) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.hash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getOrLoad(java.lang.Object arg0) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.cache.LocalCache.get
        // Доступ к полям: com.google.common.cache.LocalCache.defaultLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableMap getAllPresent(java.lang.Iterable arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: com.google.common.collect.Maps.newLinkedHashMap, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.cache.LocalCache.get
        // Доступ к полям: com.google.common.cache.LocalCache.globalStatsCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableMap getAll(java.lang.Iterable arg0) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 142
        // Строковые константы: "loadAll failed to return a val..."
        // Вызовы методов: com.google.common.collect.Maps.newLinkedHashMap, com.google.common.collect.Sets.newLinkedHashSet, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.google.common.cache.LocalCache.defaultLoader, com.google.common.cache.LocalCache.globalStatsCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map loadAll(java.util.Set arg0, com.google.common.cache.CacheLoader arg1) throws java.util.concurrent.ExecutionException {
        // Байткод инструкций: 170
        // Строковые константы: " returned null map from loadAl...", " returned null keys or values ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Stopwatch.createStarted, com.google.common.cache.CacheLoader.loadAll, com.google.common.base.Stopwatch.elapsed, com.google.common.cache.AbstractCache$StatsCounter.recordLoadException и другие...
        // Доступ к полям: com.google.common.cache.LocalCache.globalStatsCounter, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.cache.LocalCache$ReferenceEntry getEntry(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.cache.LocalCache.hash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.getEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void refresh(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.hash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.refresh
        // Доступ к полям: com.google.common.cache.LocalCache.defaultLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.cache.LocalCache.hash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 104
        // Числовые константы: -1
        // Вызовы методов: com.google.common.base.Ticker.read, java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.cache.LocalCache$Segment.getLiveValue, com.google.common.base.Equivalence.equivalent и другие...
        // Доступ к полям: com.google.common.cache.LocalCache.ticker, com.google.common.cache.LocalCache.segments, com.google.common.cache.LocalCache$Segment.count, com.google.common.cache.LocalCache$Segment.table, com.google.common.cache.LocalCache.valueEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.hash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.hash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.hash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(java.lang.Object arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.cache.LocalCache.hash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.cache.LocalCache.hash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.hash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.hash, com.google.common.cache.LocalCache.segmentFor, com.google.common.cache.LocalCache$Segment.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.cache.LocalCache$Segment.clear
        // Доступ к полям: com.google.common.cache.LocalCache.segments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void invalidateAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.cache.LocalCache.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.cache.LocalCache$KeySet.<init>
        // Доступ к полям: com.google.common.cache.LocalCache.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.cache.LocalCache$Values.<init>
        // Доступ к полям: com.google.common.cache.LocalCache.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.cache.LocalCache$EntrySet.<init>
        // Доступ к полям: com.google.common.cache.LocalCache.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.ArrayList toArrayList(java.util.Collection arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Collection.size, java.util.ArrayList.<init>, java.util.Collection.iterator, com.google.common.collect.Iterators.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean removeIf(java.util.function.BiPredicate arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.cache.LocalCache.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Object lambda$merge$2(java.lang.Object arg0, java.util.function.BiFunction arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.function.BiFunction.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$computeIfPresent$1(java.util.function.BiFunction arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.function.BiFunction.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$computeIfAbsent$0(java.util.function.Function arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.function.Function.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.ArrayList access$200(java.util.Collection arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.LocalCache.toArrayList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
