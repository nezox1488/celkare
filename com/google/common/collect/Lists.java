package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Lists.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Lists {

    // ========== МЕТОДЫ ==========

    private Lists() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.ArrayList newArrayList() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.ArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.ArrayList newArrayList(java.lang.Object[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Lists.computeArrayListCapacity, java.util.ArrayList.<init>, java.util.Collections.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int computeArrayListCapacity(int arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "arraySize"
        // Числовые константы: 5
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.primitives.Ints.saturatedCast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.util.ArrayList newArrayList(java.lang.Iterable arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Collections2.cast, java.util.ArrayList.<init>, java.lang.Iterable.iterator, com.google.common.collect.Lists.newArrayList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.ArrayList newArrayList(java.util.Iterator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Lists.newArrayList, com.google.common.collect.Iterators.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.ArrayList newArrayListWithCapacity(int arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "initialArraySize"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, java.util.ArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.ArrayList newArrayListWithExpectedSize(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Lists.computeArrayListCapacity, java.util.ArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.LinkedList newLinkedList() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.LinkedList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.LinkedList newLinkedList(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Lists.newLinkedList, com.google.common.collect.Iterables.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.CopyOnWriteArrayList newCopyOnWriteArrayList() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.CopyOnWriteArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.CopyOnWriteArrayList newCopyOnWriteArrayList(java.lang.Iterable arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Collections2.cast, com.google.common.collect.Lists.newArrayList, java.util.concurrent.CopyOnWriteArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List asList(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Lists$OnePlusArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List asList(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Lists$TwoPlusArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List cartesianProduct(java.util.List arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.CartesianList.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List cartesianProduct(java.util.List[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Arrays.asList, com.google.common.collect.Lists.cartesianProduct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List transform(java.util.List arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.Lists$TransformingRandomAccessList.<init>, com.google.common.collect.Lists$TransformingSequentialList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List partition(java.util.List arg0, int arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.Lists$RandomAccessPartition.<init>, com.google.common.collect.Lists$Partition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableList charactersOf(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Lists$StringAsImmutableList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List charactersOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Lists$CharSequenceAsList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List reverse(java.util.List arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.ImmutableList.reverse, com.google.common.collect.Lists$ReverseList.getForwardList, com.google.common.collect.Lists$RandomAccessReverseList.<init>, com.google.common.collect.Lists$ReverseList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int hashCodeImpl(java.util.List arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean equalsImpl(java.util.List arg0, java.lang.Object arg1) {
        // Байткод инструкций: 61
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.List.size, java.util.List.get, com.google.common.base.Objects.equal, java.util.List.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean addAllImpl(java.util.List arg0, int arg1, java.lang.Iterable arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.List.listIterator, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.ListIterator.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int indexOfImpl(java.util.List arg0, java.lang.Object arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.collect.Lists.indexOfRandomAccess, java.util.List.listIterator, java.util.ListIterator.hasNext, java.util.ListIterator.next, com.google.common.base.Objects.equal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int indexOfRandomAccess(java.util.List arg0, java.lang.Object arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int lastIndexOfImpl(java.util.List arg0, java.lang.Object arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.collect.Lists.lastIndexOfRandomAccess, java.util.List.size, java.util.List.listIterator, java.util.ListIterator.hasPrevious, java.util.ListIterator.previous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int lastIndexOfRandomAccess(java.util.List arg0, java.lang.Object arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.ListIterator listIteratorImpl(java.util.List arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Lists$AbstractListWrapper.<init>, com.google.common.collect.Lists$AbstractListWrapper.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List subListImpl(java.util.List arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Lists$1.<init>, com.google.common.collect.Lists$2.<init>, java.util.List.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List cast(java.lang.Iterable arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
