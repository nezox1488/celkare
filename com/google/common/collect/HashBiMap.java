package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/HashBiMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class HashBiMap extends com.google.common.collect.Maps$IteratorBasedAbstractMap implements com.google.common.collect.BiMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final double LOAD_FACTOR = 1.0;
    private transient com.google.common.collect.HashBiMap$BiEntry[] hashTableKToV;
    private transient com.google.common.collect.HashBiMap$BiEntry[] hashTableVToK;
    private transient com.google.common.collect.HashBiMap$BiEntry firstInKeyInsertionOrder;
    private transient com.google.common.collect.HashBiMap$BiEntry lastInKeyInsertionOrder;
    private transient int size;
    private transient int mask;
    private transient int modCount;
    private transient com.google.common.collect.BiMap inverse;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.HashBiMap create() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.HashBiMap.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.HashBiMap create(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.HashBiMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.HashBiMap create(java.util.Map arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, com.google.common.collect.HashBiMap.create, com.google.common.collect.HashBiMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private HashBiMap(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps$IteratorBasedAbstractMap.<init>, com.google.common.collect.HashBiMap.init
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init(int arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "expectedSize"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.Hashing.closedTableSize, com.google.common.collect.HashBiMap.createTable
        // Доступ к полям: com.google.common.collect.HashBiMap.hashTableKToV, com.google.common.collect.HashBiMap.hashTableVToK, com.google.common.collect.HashBiMap.firstInKeyInsertionOrder, com.google.common.collect.HashBiMap.lastInKeyInsertionOrder, com.google.common.collect.HashBiMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void delete(com.google.common.collect.HashBiMap$BiEntry arg0) {
        // Байткод инструкций: 123
        // Доступ к полям: com.google.common.collect.HashBiMap$BiEntry.keyHash, com.google.common.collect.HashBiMap.mask, com.google.common.collect.HashBiMap.hashTableKToV, com.google.common.collect.HashBiMap$BiEntry.nextInKToVBucket, com.google.common.collect.HashBiMap$BiEntry.valueHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void insert(com.google.common.collect.HashBiMap$BiEntry arg0, com.google.common.collect.HashBiMap$BiEntry arg1) {
        // Байткод инструкций: 108
        // Доступ к полям: com.google.common.collect.HashBiMap$BiEntry.keyHash, com.google.common.collect.HashBiMap.mask, com.google.common.collect.HashBiMap.hashTableKToV, com.google.common.collect.HashBiMap$BiEntry.nextInKToVBucket, com.google.common.collect.HashBiMap$BiEntry.valueHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.google.common.collect.HashBiMap$BiEntry seekByKey(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.base.Objects.equal
        // Доступ к полям: com.google.common.collect.HashBiMap.hashTableKToV, com.google.common.collect.HashBiMap.mask, com.google.common.collect.HashBiMap$BiEntry.keyHash, com.google.common.collect.HashBiMap$BiEntry.key, com.google.common.collect.HashBiMap$BiEntry.nextInKToVBucket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.HashBiMap$BiEntry seekByValue(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.base.Objects.equal
        // Доступ к полям: com.google.common.collect.HashBiMap.hashTableVToK, com.google.common.collect.HashBiMap.mask, com.google.common.collect.HashBiMap$BiEntry.valueHash, com.google.common.collect.HashBiMap$BiEntry.value, com.google.common.collect.HashBiMap$BiEntry.nextInVToKBucket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.Hashing.smearedHash, com.google.common.collect.HashBiMap.seekByKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.Hashing.smearedHash, com.google.common.collect.HashBiMap.seekByValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Hashing.smearedHash, com.google.common.collect.HashBiMap.seekByKey, com.google.common.collect.Maps.valueOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.HashBiMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object forcePut(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.HashBiMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 89
        // Строковые константы: "value already present: "
        // Вызовы методов: com.google.common.collect.Hashing.smearedHash, com.google.common.collect.HashBiMap.seekByKey, com.google.common.base.Objects.equal, com.google.common.collect.HashBiMap.seekByValue, com.google.common.collect.HashBiMap.delete и другие...
        // Доступ к полям: com.google.common.collect.HashBiMap$BiEntry.valueHash, com.google.common.collect.HashBiMap$BiEntry.value, com.google.common.collect.HashBiMap$BiEntry.prevInKeyInsertionOrder, com.google.common.collect.HashBiMap$BiEntry.nextInKeyInsertionOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object putInverse(java.lang.Object arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 84
        // Строковые константы: "value already present: "
        // Вызовы методов: com.google.common.collect.Hashing.smearedHash, com.google.common.collect.HashBiMap.seekByValue, com.google.common.base.Objects.equal, com.google.common.collect.HashBiMap.seekByKey, com.google.common.collect.HashBiMap.delete и другие...
        // Доступ к полям: com.google.common.collect.HashBiMap$BiEntry.keyHash, com.google.common.collect.HashBiMap$BiEntry.key, com.google.common.collect.HashBiMap$BiEntry.prevInKeyInsertionOrder, com.google.common.collect.HashBiMap$BiEntry.nextInKeyInsertionOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void rehashIfNecessary() {
        // Байткод инструкций: 56
        // Вызовы методов: com.google.common.collect.Hashing.needsResizing, com.google.common.collect.HashBiMap.createTable, com.google.common.collect.HashBiMap.insert и другие...
        // Доступ к полям: com.google.common.collect.HashBiMap.hashTableKToV, com.google.common.collect.HashBiMap.size, com.google.common.collect.HashBiMap.hashTableVToK, com.google.common.collect.HashBiMap.mask, com.google.common.collect.HashBiMap.firstInKeyInsertionOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.google.common.collect.HashBiMap$BiEntry[] createTable(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.collect.Hashing.smearedHash, com.google.common.collect.HashBiMap.seekByKey, com.google.common.collect.HashBiMap.delete
        // Доступ к полям: com.google.common.collect.HashBiMap$BiEntry.prevInKeyInsertionOrder, com.google.common.collect.HashBiMap$BiEntry.nextInKeyInsertionOrder, com.google.common.collect.HashBiMap$BiEntry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.google.common.collect.HashBiMap.size, com.google.common.collect.HashBiMap.hashTableKToV, com.google.common.collect.HashBiMap.hashTableVToK, com.google.common.collect.HashBiMap.firstInKeyInsertionOrder, com.google.common.collect.HashBiMap.lastInKeyInsertionOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.HashBiMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.HashBiMap$KeySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set values() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.HashBiMap.inverse, com.google.common.collect.BiMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.HashBiMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.function.BiConsumer.accept
        // Доступ к полям: com.google.common.collect.HashBiMap.firstInKeyInsertionOrder, com.google.common.collect.HashBiMap$BiEntry.key, com.google.common.collect.HashBiMap$BiEntry.value, com.google.common.collect.HashBiMap$BiEntry.nextInKeyInsertionOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replaceAll(java.util.function.BiFunction arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.HashBiMap.clear, java.util.function.BiFunction.apply, com.google.common.collect.HashBiMap.put
        // Доступ к полям: com.google.common.collect.HashBiMap.firstInKeyInsertionOrder, com.google.common.collect.HashBiMap$BiEntry.key, com.google.common.collect.HashBiMap$BiEntry.value, com.google.common.collect.HashBiMap$BiEntry.nextInKeyInsertionOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.BiMap inverse() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.HashBiMap$Inverse.<init>
        // Доступ к полям: com.google.common.collect.HashBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, com.google.common.collect.Serialization.writeMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.google.common.collect.HashBiMap.init, com.google.common.collect.Serialization.readCount, com.google.common.collect.Serialization.populateMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps$IteratorBasedAbstractMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.HashBiMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.HashBiMap$BiEntry access$000(com.google.common.collect.HashBiMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.HashBiMap.firstInKeyInsertionOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(com.google.common.collect.HashBiMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.HashBiMap.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$200(com.google.common.collect.HashBiMap arg0, com.google.common.collect.HashBiMap$BiEntry arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.HashBiMap.delete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.HashBiMap$BiEntry access$300(com.google.common.collect.HashBiMap arg0, java.lang.Object arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.HashBiMap.seekByKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.HashBiMap$BiEntry access$400(com.google.common.collect.HashBiMap arg0, java.lang.Object arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.HashBiMap.seekByValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$500(com.google.common.collect.HashBiMap arg0, com.google.common.collect.HashBiMap$BiEntry arg1, com.google.common.collect.HashBiMap$BiEntry arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.HashBiMap.insert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$700(com.google.common.collect.HashBiMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.HashBiMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.Object access$800(com.google.common.collect.HashBiMap arg0, java.lang.Object arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.HashBiMap.putInverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
