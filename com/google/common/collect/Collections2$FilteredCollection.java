package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Collections2$FilteredCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Collections2$FilteredCollection extends java.util.AbstractCollection {

    // ========== ПОЛЯ ==========
    final java.util.Collection unfiltered;
    final com.google.common.base.Predicate predicate;

    // ========== МЕТОДЫ ==========

    Collections2$FilteredCollection(java.util.Collection arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.AbstractCollection.<init>
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.unfiltered, com.google.common.collect.Collections2$FilteredCollection.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.Collections2$FilteredCollection createCombined(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Predicates.and, com.google.common.collect.Collections2$FilteredCollection.<init>
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.unfiltered, com.google.common.collect.Collections2$FilteredCollection.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Predicate.apply, com.google.common.base.Preconditions.checkArgument, java.util.Collection.add
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.predicate, com.google.common.collect.Collections2$FilteredCollection.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Predicate.apply, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.predicate, com.google.common.collect.Collections2$FilteredCollection.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Iterables.removeIf
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.unfiltered, com.google.common.collect.Collections2$FilteredCollection.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Collections2.safeContains, com.google.common.base.Predicate.apply
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.unfiltered, com.google.common.collect.Collections2$FilteredCollection.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Collections2.containsAllImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.Iterables.any
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.unfiltered, com.google.common.collect.Collections2$FilteredCollection.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Collection.iterator, com.google.common.collect.Iterators.filter
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.unfiltered, com.google.common.collect.Collections2$FilteredCollection.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Collection.spliterator, com.google.common.collect.CollectSpliterators.filter
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.unfiltered, com.google.common.collect.Collections2$FilteredCollection.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Collection.forEach
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Collections2$FilteredCollection.contains, java.util.Collection.remove
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.getClass, com.google.common.collect.Collections2$FilteredCollection.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Collections2$FilteredCollection.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Collection.removeIf
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Collections2$FilteredCollection.iterator, com.google.common.collect.Iterators.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Collections2$FilteredCollection.iterator, com.google.common.collect.Lists.newArrayList, java.util.ArrayList.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Collections2$FilteredCollection.iterator, com.google.common.collect.Lists.newArrayList, java.util.ArrayList.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean lambda$removeIf$2(java.util.function.Predicate arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.base.Predicate.apply, java.util.function.Predicate.test
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$retainAll$1(java.util.Collection arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Collection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void lambda$forEach$0(java.util.function.Consumer arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Predicate.test, java.util.function.Consumer.accept
        // Доступ к полям: com.google.common.collect.Collections2$FilteredCollection.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
