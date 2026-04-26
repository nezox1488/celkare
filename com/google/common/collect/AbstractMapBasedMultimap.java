package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractMapBasedMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractMapBasedMultimap extends com.google.common.collect.AbstractMultimap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private transient java.util.Map map;
    private transient int totalSize;
    private static final long serialVersionUID = 2447537837011683357;

    // ========== МЕТОДЫ ==========

    protected AbstractMapBasedMultimap(java.util.Map arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.AbstractMultimap.<init>, java.util.Map.isEmpty, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void setMap(java.util.Map arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Collection.isEmpty
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map, com.google.common.collect.AbstractMapBasedMultimap.totalSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Collection createUnmodifiableEmptyCollection() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap.createCollection, com.google.common.collect.AbstractMapBasedMultimap.unmodifiableCollectionSubclass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.util.Collection createCollection();

    java.util.Collection createCollection(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap.createCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map backingMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.totalSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 52
        // Строковые константы: "New Collection violated the Co..."
        // Вызовы методов: java.util.Map.get, com.google.common.collect.AbstractMapBasedMultimap.createCollection, java.util.Collection.add, java.util.Map.put, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map, com.google.common.collect.AbstractMapBasedMultimap.totalSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.Collection getOrCreateCollection(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Map.get, com.google.common.collect.AbstractMapBasedMultimap.createCollection, java.util.Map.put
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection replaceValues(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, com.google.common.collect.AbstractMapBasedMultimap.removeAll, com.google.common.collect.AbstractMapBasedMultimap.getOrCreateCollection, com.google.common.collect.AbstractMapBasedMultimap.createCollection и другие...
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.totalSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection removeAll(java.lang.Object arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Map.remove, com.google.common.collect.AbstractMapBasedMultimap.createUnmodifiableEmptyCollection, com.google.common.collect.AbstractMapBasedMultimap.createCollection, java.util.Collection.addAll, java.util.Collection.size
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map, com.google.common.collect.AbstractMapBasedMultimap.totalSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Collection unmodifiableCollectionSubclass(java.util.Collection arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.collect.Sets.unmodifiableNavigableSet, java.util.Collections.unmodifiableSortedSet, java.util.Collections.unmodifiableSet, java.util.Collections.unmodifiableList, java.util.Collections.unmodifiableCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Collection.clear
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map, com.google.common.collect.AbstractMapBasedMultimap.totalSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Collection get(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.get, com.google.common.collect.AbstractMapBasedMultimap.createCollection, com.google.common.collect.AbstractMapBasedMultimap.wrapCollection
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection wrapCollection(java.lang.Object arg0, java.util.Collection arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedNavigableSet.<init>, com.google.common.collect.AbstractMapBasedMultimap$WrappedSortedSet.<init>, com.google.common.collect.AbstractMapBasedMultimap$WrappedSet.<init>, com.google.common.collect.AbstractMapBasedMultimap.wrapList, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List wrapList(java.lang.Object arg0, java.util.List arg1, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList.<init>, com.google.common.collect.AbstractMapBasedMultimap$WrappedList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Iterator iteratorOrListIterator(java.util.Collection arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.List.listIterator, java.util.Collection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createKeySet() {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$NavigableKeySet.<init>, com.google.common.collect.AbstractMapBasedMultimap$SortedKeySet.<init>, com.google.common.collect.AbstractMapBasedMultimap$KeySet.<init>
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void removeValuesForKey(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Maps.safeRemove, java.util.Collection.size, java.util.Collection.clear
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map, com.google.common.collect.AbstractMapBasedMultimap.totalSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMultimap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator valueIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator valueSpliterator() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.values, java.util.Collection.spliterator, com.google.common.collect.AbstractMapBasedMultimap.size, com.google.common.collect.CollectSpliterators.flatMap
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection entries() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMultimap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Spliterator entrySpliterator() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.spliterator, com.google.common.collect.AbstractMapBasedMultimap.size, com.google.common.collect.CollectSpliterators.flatMap
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Map.forEach
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Map createAsMap() {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$NavigableAsMap.<init>, com.google.common.collect.AbstractMapBasedMultimap$SortedAsMap.<init>, com.google.common.collect.AbstractMapBasedMultimap$AsMap.<init>
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$forEach$3(java.util.function.BiConsumer arg0, java.lang.Object arg1, java.util.Collection arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collection.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$null$2(java.util.function.BiConsumer arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.BiConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.Spliterator lambda$entrySpliterator$1(java.util.Map$Entry arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, java.util.Collection.spliterator, com.google.common.collect.CollectSpliterators.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map$Entry lambda$null$0(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps.immutableEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map access$000(com.google.common.collect.AbstractMapBasedMultimap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Iterator access$100(java.util.Collection arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap.iteratorOrListIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$210(com.google.common.collect.AbstractMapBasedMultimap arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.totalSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$208(com.google.common.collect.AbstractMapBasedMultimap arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.totalSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(com.google.common.collect.AbstractMapBasedMultimap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.totalSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$202(com.google.common.collect.AbstractMapBasedMultimap arg0, int arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap.totalSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.List access$300(com.google.common.collect.AbstractMapBasedMultimap arg0, java.lang.Object arg1, java.util.List arg2, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap.wrapList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$400(com.google.common.collect.AbstractMapBasedMultimap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap.removeValuesForKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
