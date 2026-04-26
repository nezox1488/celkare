package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MapMakerInternalMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class MapMakerInternalMap extends java.util.AbstractMap implements java.util.concurrent.ConcurrentMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_THRESHOLD = 63;
    static final int DRAIN_MAX = 16;
    static final long CLEANUP_EXECUTOR_DELAY_SECS = 60;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient com.google.common.collect.MapMakerInternalMap$Segment[] segments;
    final int concurrencyLevel;
    final com.google.common.base.Equivalence keyEquivalence;
    final transient com.google.common.collect.MapMakerInternalMap$InternalEntryHelper entryHelper;
    static final com.google.common.collect.MapMakerInternalMap$WeakValueReference UNSET_WEAK_VALUE_REFERENCE;
    transient java.util.Set keySet;
    transient java.util.Collection values;
    transient java.util.Set entrySet;
    private static final long serialVersionUID = 5;

    // ========== МЕТОДЫ ==========

    private MapMakerInternalMap(com.google.common.collect.MapMaker arg0, com.google.common.collect.MapMakerInternalMap$InternalEntryHelper arg1) {
        // Байткод инструкций: 94
        // Числовые константы: 65536, 1073741824
        // Вызовы методов: java.util.AbstractMap.<init>, com.google.common.collect.MapMaker.getConcurrencyLevel, java.lang.Math.min, com.google.common.collect.MapMaker.getKeyEquivalence, com.google.common.collect.MapMaker.getInitialCapacity и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.concurrencyLevel, com.google.common.collect.MapMakerInternalMap.keyEquivalence, com.google.common.collect.MapMakerInternalMap.entryHelper, com.google.common.collect.MapMakerInternalMap.segmentShift, com.google.common.collect.MapMakerInternalMap.segmentMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.MapMakerInternalMap create(com.google.common.collect.MapMaker arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.google.common.collect.MapMaker.getKeyStrength, com.google.common.collect.MapMaker.getValueStrength, com.google.common.collect.MapMakerInternalMap$StrongKeyStrongValueEntry$Helper.instance, com.google.common.collect.MapMakerInternalMap.<init>, com.google.common.collect.MapMakerInternalMap$StrongKeyWeakValueEntry$Helper.instance и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap$Strength.STRONG, com.google.common.collect.MapMakerInternalMap$Strength.WEAK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.MapMakerInternalMap$WeakValueReference unsetWeakValueReference() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.UNSET_WEAK_VALUE_REFERENCE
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

    com.google.common.collect.MapMakerInternalMap$InternalEntry copyEntry(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0, com.google.common.collect.MapMakerInternalMap$InternalEntry arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntry.getHash, com.google.common.collect.MapMakerInternalMap.segmentFor, com.google.common.collect.MapMakerInternalMap$Segment.copyEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int hash(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Equivalence.hash, com.google.common.collect.MapMakerInternalMap.rehash
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.keyEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void reclaimValue(com.google.common.collect.MapMakerInternalMap$WeakValueReference arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$WeakValueReference.getEntry, com.google.common.collect.MapMakerInternalMap$InternalEntry.getHash, com.google.common.collect.MapMakerInternalMap.segmentFor, com.google.common.collect.MapMakerInternalMap$InternalEntry.getKey, com.google.common.collect.MapMakerInternalMap$Segment.reclaimValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reclaimKey(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntry.getHash, com.google.common.collect.MapMakerInternalMap.segmentFor, com.google.common.collect.MapMakerInternalMap$Segment.reclaimKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isLiveForTesting(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntry.getHash, com.google.common.collect.MapMakerInternalMap.segmentFor, com.google.common.collect.MapMakerInternalMap$Segment.getLiveValueForTesting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.collect.MapMakerInternalMap$Segment segmentFor(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.segments, com.google.common.collect.MapMakerInternalMap.segmentShift, com.google.common.collect.MapMakerInternalMap.segmentMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMakerInternalMap$Segment createSegment(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntryHelper.newSegment
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.entryHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getLiveValue(com.google.common.collect.MapMakerInternalMap$InternalEntry arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntry.getKey, com.google.common.collect.MapMakerInternalMap$InternalEntry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final com.google.common.collect.MapMakerInternalMap$Segment[] newSegmentArray(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMakerInternalMap$Strength keyStrength() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntryHelper.keyStrength
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.entryHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMakerInternalMap$Strength valueStrength() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntryHelper.valueStrength
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.entryHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.base.Equivalence valueEquivalence() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntryHelper.valueStrength, com.google.common.collect.MapMakerInternalMap$Strength.defaultEquivalence
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.entryHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 70
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.segments, com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.primitives.Ints.saturatedCast
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.segments, com.google.common.collect.MapMakerInternalMap$Segment.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap.hash, com.google.common.collect.MapMakerInternalMap.segmentFor, com.google.common.collect.MapMakerInternalMap$Segment.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.MapMakerInternalMap$InternalEntry getEntry(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap.hash, com.google.common.collect.MapMakerInternalMap.segmentFor, com.google.common.collect.MapMakerInternalMap$Segment.getEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap.hash, com.google.common.collect.MapMakerInternalMap.segmentFor, com.google.common.collect.MapMakerInternalMap$Segment.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 99
        // Числовые константы: -1
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceArray.length, java.util.concurrent.atomic.AtomicReferenceArray.get, com.google.common.collect.MapMakerInternalMap$Segment.getLiveValue, com.google.common.collect.MapMakerInternalMap.valueEquivalence, com.google.common.base.Equivalence.equivalent и другие...
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.segments, com.google.common.collect.MapMakerInternalMap$Segment.count, com.google.common.collect.MapMakerInternalMap$Segment.table, com.google.common.collect.MapMakerInternalMap$Segment.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.MapMakerInternalMap.hash, com.google.common.collect.MapMakerInternalMap.segmentFor, com.google.common.collect.MapMakerInternalMap$Segment.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putIfAbsent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.MapMakerInternalMap.hash, com.google.common.collect.MapMakerInternalMap.segmentFor, com.google.common.collect.MapMakerInternalMap$Segment.put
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
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap.hash, com.google.common.collect.MapMakerInternalMap.segmentFor, com.google.common.collect.MapMakerInternalMap$Segment.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap.hash, com.google.common.collect.MapMakerInternalMap.segmentFor, com.google.common.collect.MapMakerInternalMap$Segment.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.MapMakerInternalMap.hash, com.google.common.collect.MapMakerInternalMap.segmentFor, com.google.common.collect.MapMakerInternalMap$Segment.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.MapMakerInternalMap.hash, com.google.common.collect.MapMakerInternalMap.segmentFor, com.google.common.collect.MapMakerInternalMap$Segment.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Segment.clear
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.segments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$KeySet.<init>
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$Values.<init>
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$EntrySet.<init>
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.entrySet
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

    java.lang.Object writeReplace() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap$InternalEntryHelper.keyStrength, com.google.common.collect.MapMakerInternalMap$InternalEntryHelper.valueStrength, com.google.common.collect.MapMakerInternalMap$Strength.defaultEquivalence, com.google.common.collect.MapMakerInternalMap$SerializationProxy.<init>
        // Доступ к полям: com.google.common.collect.MapMakerInternalMap.entryHelper, com.google.common.collect.MapMakerInternalMap.keyEquivalence, com.google.common.collect.MapMakerInternalMap.concurrencyLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.ArrayList access$800(java.util.Collection arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.MapMakerInternalMap.toArrayList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
