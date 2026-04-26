package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractMapBasedMultimap$WrappedCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class AbstractMapBasedMultimap$WrappedCollection extends java.util.AbstractCollection {

    // ========== ПОЛЯ ==========
    final java.lang.Object key;
    java.util.Collection delegate;
    final com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection ancestor;
    final java.util.Collection ancestorDelegate;
    final com.google.common.collect.AbstractMapBasedMultimap this$0;

    // ========== МЕТОДЫ ==========

    AbstractMapBasedMultimap$WrappedCollection(com.google.common.collect.AbstractMapBasedMultimap arg0, java.lang.Object arg1, java.util.Collection arg2, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.AbstractCollection.<init>, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.getDelegate
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.this$0, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.key, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.ancestor, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.ancestorDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void refreshIfEmpty() {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.refreshIfEmpty, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.getDelegate, java.util.ConcurrentModificationException.<init>, java.util.Collection.isEmpty, com.google.common.collect.AbstractMapBasedMultimap.access$000
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.ancestor, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.ancestorDelegate, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.this$0, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void removeIfEmpty() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.removeIfEmpty, java.util.Collection.isEmpty, com.google.common.collect.AbstractMapBasedMultimap.access$000, java.util.Map.remove
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.ancestor, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.this$0, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object getKey() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void addToMap() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.addToMap, com.google.common.collect.AbstractMapBasedMultimap.access$000, java.util.Map.put
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.ancestor, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.this$0, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.key, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.refreshIfEmpty, java.util.Collection.size
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.refreshIfEmpty, java.util.Collection.equals
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.refreshIfEmpty, java.util.Collection.hashCode
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.refreshIfEmpty, java.lang.Object.toString
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection getDelegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.refreshIfEmpty, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection$WrappedIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.refreshIfEmpty, java.util.Collection.spliterator
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.refreshIfEmpty, java.util.Collection.isEmpty, java.util.Collection.add, com.google.common.collect.AbstractMapBasedMultimap.access$208, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.addToMap
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection getAncestor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.ancestor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.Collection.isEmpty, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.size, java.util.Collection.addAll, java.util.Collection.size, com.google.common.collect.AbstractMapBasedMultimap.access$200
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.refreshIfEmpty, java.util.Collection.contains
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.refreshIfEmpty, java.util.Collection.containsAll
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.size, java.util.Collection.clear, com.google.common.collect.AbstractMapBasedMultimap.access$200, com.google.common.collect.AbstractMapBasedMultimap.access$202, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.removeIfEmpty
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.refreshIfEmpty, java.util.Collection.remove, com.google.common.collect.AbstractMapBasedMultimap.access$210, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.removeIfEmpty
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.Collection.isEmpty, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.size, java.util.Collection.removeAll, java.util.Collection.size, com.google.common.collect.AbstractMapBasedMultimap.access$200
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.size, java.util.Collection.retainAll, java.util.Collection.size, com.google.common.collect.AbstractMapBasedMultimap.access$200
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.delegate, com.google.common.collect.AbstractMapBasedMultimap$WrappedCollection.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
