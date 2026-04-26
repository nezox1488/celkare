package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/RegularImmutableSortedSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class RegularImmutableSortedSet extends com.google.common.collect.ImmutableSortedSet {

    // ========== ПОЛЯ ==========
    static final com.google.common.collect.RegularImmutableSortedSet NATURAL_EMPTY_SET;
    private final transient com.google.common.collect.ImmutableList elements;

    // ========== МЕТОДЫ ==========

    RegularImmutableSortedSet(com.google.common.collect.ImmutableList arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.<init>
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.UnmodifiableIterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.iterator
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.UnmodifiableIterator descendingIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableList.reverse, com.google.common.collect.ImmutableList.iterator
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.asList, com.google.common.collect.ImmutableList.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableList.forEach
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.size
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.unsafeBinarySearch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(java.util.Collection arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: com.google.common.collect.Multiset.elementSet, com.google.common.collect.RegularImmutableSortedSet.comparator, com.google.common.collect.SortedIterables.hasSameComparator, java.util.Collection.size, com.google.common.collect.ImmutableSortedSet.containsAll и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int unsafeBinarySearch(java.lang.Object arg0) throws java.lang.ClassCastException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.unsafeComparator, java.util.Collections.binarySearch
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean isPartialView() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.isPartialView
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int copyIntoArray(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableList.copyIntoArray
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.size, java.util.Set.size, com.google.common.collect.RegularImmutableSortedSet.isEmpty, com.google.common.collect.SortedIterables.hasSameComparator, java.util.Set.iterator и другие...
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object first() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.isEmpty, java.util.NoSuchElementException.<init>, com.google.common.collect.ImmutableList.get
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object last() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.isEmpty, java.util.NoSuchElementException.<init>, com.google.common.collect.RegularImmutableSortedSet.size, com.google.common.collect.ImmutableList.get
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lower(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.headIndex, com.google.common.collect.ImmutableList.get
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object floor(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.headIndex, com.google.common.collect.ImmutableList.get
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object ceiling(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.tailIndex, com.google.common.collect.RegularImmutableSortedSet.size, com.google.common.collect.ImmutableList.get
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object higher(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.tailIndex, com.google.common.collect.RegularImmutableSortedSet.size, com.google.common.collect.ImmutableList.get
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSortedSet headSetImpl(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.headIndex, com.google.common.collect.RegularImmutableSortedSet.getSubSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int headIndex(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.RegularImmutableSortedSet.comparator, com.google.common.collect.SortedLists.binarySearch
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements, com.google.common.collect.SortedLists$KeyPresentBehavior.FIRST_AFTER, com.google.common.collect.SortedLists$KeyPresentBehavior.FIRST_PRESENT, com.google.common.collect.SortedLists$KeyAbsentBehavior.NEXT_HIGHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.google.common.collect.ImmutableSortedSet subSetImpl(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.tailSetImpl, com.google.common.collect.ImmutableSortedSet.headSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSortedSet tailSetImpl(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.tailIndex, com.google.common.collect.RegularImmutableSortedSet.size, com.google.common.collect.RegularImmutableSortedSet.getSubSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int tailIndex(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.RegularImmutableSortedSet.comparator, com.google.common.collect.SortedLists.binarySearch
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements, com.google.common.collect.SortedLists$KeyPresentBehavior.FIRST_PRESENT, com.google.common.collect.SortedLists$KeyPresentBehavior.FIRST_AFTER, com.google.common.collect.SortedLists$KeyAbsentBehavior.NEXT_HIGHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.util.Comparator unsafeComparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.RegularImmutableSortedSet getSubSet(int arg0, int arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.size, com.google.common.collect.ImmutableList.subList, com.google.common.collect.RegularImmutableSortedSet.<init>, com.google.common.collect.RegularImmutableSortedSet.emptySet
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements, com.google.common.collect.RegularImmutableSortedSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int indexOf(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.unsafeComparator, com.google.common.collect.SortedLists.binarySearch
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements, com.google.common.collect.SortedLists$KeyPresentBehavior.ANY_PRESENT, com.google.common.collect.SortedLists$KeyAbsentBehavior.INVERTED_INSERTION_INDEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.google.common.collect.ImmutableList createAsList() {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.size, com.google.common.collect.ImmutableSortedAsList.<init>
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSortedSet createDescendingSet() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Ordering.from, com.google.common.collect.Ordering.reverse, com.google.common.collect.RegularImmutableSortedSet.isEmpty, com.google.common.collect.RegularImmutableSortedSet.emptySet, com.google.common.collect.ImmutableList.reverse
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.comparator, com.google.common.collect.RegularImmutableSortedSet.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator descendingIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.descendingIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
