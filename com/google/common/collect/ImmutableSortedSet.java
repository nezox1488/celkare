package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableSortedSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ImmutableSortedSet extends com.google.common.collect.ImmutableSortedSetFauxverideShim implements java.util.NavigableSet, com.google.common.collect.SortedIterable {

    // ========== ПОЛЯ ==========
    static final int SPLITERATOR_CHARACTERISTICS = 1301;
    final transient java.util.Comparator comparator;
    transient com.google.common.collect.ImmutableSortedSet descendingSet;

    // ========== МЕТОДЫ ==========

    public static java.util.stream.Collector toImmutableSortedSet(java.util.Comparator arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.CollectCollectors.toImmutableSortedSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.RegularImmutableSortedSet emptySet(java.util.Comparator arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.Ordering.natural, java.lang.Object.equals, com.google.common.collect.ImmutableList.of, com.google.common.collect.RegularImmutableSortedSet.<init>
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.NATURAL_EMPTY_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet method7() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedSet.NATURAL_EMPTY_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet method7(java.lang.Comparable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableList.of, com.google.common.collect.Ordering.natural, com.google.common.collect.RegularImmutableSortedSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet method7(java.lang.Comparable arg0, java.lang.Comparable arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.ImmutableSortedSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet method7(java.lang.Comparable arg0, java.lang.Comparable arg1, java.lang.Comparable arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.ImmutableSortedSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet method7(java.lang.Comparable arg0, java.lang.Comparable arg1, java.lang.Comparable arg2, java.lang.Comparable arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.ImmutableSortedSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet method7(java.lang.Comparable arg0, java.lang.Comparable arg1, java.lang.Comparable arg2, java.lang.Comparable arg3, java.lang.Comparable arg4) {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.ImmutableSortedSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet method7(java.lang.Comparable arg0, java.lang.Comparable arg1, java.lang.Comparable arg2, java.lang.Comparable arg3, java.lang.Comparable arg4, java.lang.Comparable arg5, java.lang.Comparable[] arg6) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.System.arraycopy, com.google.common.collect.Ordering.natural, com.google.common.collect.ImmutableSortedSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet copyOf(java.lang.Comparable[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Ordering.natural, [Ljava.lang.Comparable;.clone, com.google.common.collect.ImmutableSortedSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet copyOf(java.lang.Iterable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.ImmutableSortedSet.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet copyOf(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.ImmutableSortedSet.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet copyOf(java.util.Iterator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.ImmutableSortedSet.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet copyOf(java.util.Comparator arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet$Builder.<init>, com.google.common.collect.ImmutableSortedSet$Builder.addAll, com.google.common.collect.ImmutableSortedSet$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet copyOf(java.util.Comparator arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.SortedIterables.hasSameComparator, com.google.common.collect.ImmutableSortedSet.isPartialView, com.google.common.collect.Iterables.toArray, com.google.common.collect.ImmutableSortedSet.construct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet copyOf(java.util.Comparator arg0, java.util.Collection arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet copyOfSorted(java.util.SortedSet arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.SortedIterables.comparator, com.google.common.collect.ImmutableList.copyOf, com.google.common.collect.ImmutableList.isEmpty, com.google.common.collect.ImmutableSortedSet.emptySet, com.google.common.collect.RegularImmutableSortedSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableSortedSet construct(java.util.Comparator arg0, int arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.emptySet, com.google.common.collect.ObjectArrays.checkElementsNotNull, java.util.Arrays.sort, java.util.Comparator.compare, java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet$Builder orderedBy(java.util.Comparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet$Builder reverseOrder() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.Ordering.reverse, com.google.common.collect.ImmutableSortedSet$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSortedSet$Builder naturalOrder() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.ImmutableSortedSet$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int unsafeCompare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.unsafeCompare
        // Доступ к полям: com.google.common.collect.ImmutableSortedSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int unsafeCompare(java.util.Comparator arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Comparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    ImmutableSortedSet(java.util.Comparator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSortedSetFauxverideShim.<init>
        // Доступ к полям: com.google.common.collect.ImmutableSortedSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.ImmutableSortedSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.google.common.collect.UnmodifiableIterator iterator();

    public com.google.common.collect.ImmutableSortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet headSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableSortedSet.headSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet subSet(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Comparator.compare, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.ImmutableSortedSet.subSetImpl
        // Доступ к полям: com.google.common.collect.ImmutableSortedSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet tailSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableSortedSet.tailSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.google.common.collect.ImmutableSortedSet headSetImpl(java.lang.Object arg0, boolean arg1);

    abstract com.google.common.collect.ImmutableSortedSet subSetImpl(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3);

    abstract com.google.common.collect.ImmutableSortedSet tailSetImpl(java.lang.Object arg0, boolean arg1);

    public java.lang.Object lower(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.headSet, com.google.common.collect.ImmutableSortedSet.descendingIterator, com.google.common.collect.Iterators.getNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object floor(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.headSet, com.google.common.collect.ImmutableSortedSet.descendingIterator, com.google.common.collect.Iterators.getNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object ceiling(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.tailSet, com.google.common.collect.Iterables.getFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object higher(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.tailSet, com.google.common.collect.Iterables.getFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object first() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.iterator, com.google.common.collect.UnmodifiableIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object last() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.descendingIterator, com.google.common.collect.UnmodifiableIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object pollFirst() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object pollLast() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedSet descendingSet() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.createDescendingSet
        // Доступ к полям: com.google.common.collect.ImmutableSortedSet.descendingSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSortedSet createDescendingSet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.DescendingImmutableSortedSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.size, com.google.common.collect.ImmutableSortedSet$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.google.common.collect.UnmodifiableIterator descendingIterator();

    abstract int indexOf(java.lang.Object arg0);

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.InvalidObjectException {
        // Байткод инструкций: 5
        // Строковые константы: "Use SerializedForm"
        // Вызовы методов: java.io.InvalidObjectException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.toArray, com.google.common.collect.ImmutableSortedSet$SerializedForm.<init>
        // Доступ к полям: com.google.common.collect.ImmutableSortedSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet tailSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet headSet(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet subSet(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator descendingIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.descendingIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet descendingSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableSortedSet.descendingSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
