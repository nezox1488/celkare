package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Multisets.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Multisets {

    // ========== ПОЛЯ ==========
    private static final com.google.common.collect.Ordering DECREASING_COUNT_ORDERING;

    // ========== МЕТОДЫ ==========

    private Multisets() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.collect.Multiset unmodifiableMultiset(com.google.common.collect.Multiset arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multisets$UnmodifiableMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multiset unmodifiableMultiset(com.google.common.collect.ImmutableMultiset arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.SortedMultiset unmodifiableSortedMultiset(com.google.common.collect.SortedMultiset arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.UnmodifiableSortedMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multiset$Entry immutableEntry(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multisets$ImmutableEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multiset filter(com.google.common.collect.Multiset arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Predicates.and, com.google.common.collect.Multisets$FilteredMultiset.<init>
        // Доступ к полям: com.google.common.collect.Multisets$FilteredMultiset.predicate, com.google.common.collect.Multisets$FilteredMultiset.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int inferDistinctElements(java.lang.Iterable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.Multiset.elementSet, java.util.Set.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.google.common.collect.Multiset union(com.google.common.collect.Multiset arg0, com.google.common.collect.Multiset arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multisets$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multiset intersection(com.google.common.collect.Multiset arg0, com.google.common.collect.Multiset arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multisets$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multiset sum(com.google.common.collect.Multiset arg0, com.google.common.collect.Multiset arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multisets$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Multiset difference(com.google.common.collect.Multiset arg0, com.google.common.collect.Multiset arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multisets$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean containsOccurrences(com.google.common.collect.Multiset arg0, com.google.common.collect.Multiset arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multiset.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean retainOccurrences(com.google.common.collect.Multiset arg0, com.google.common.collect.Multiset arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multisets.retainOccurrencesImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean retainOccurrencesImpl(com.google.common.collect.Multiset arg0, com.google.common.collect.Multiset arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multiset.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean removeOccurrences(com.google.common.collect.Multiset arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.collect.Multisets.removeOccurrences, com.google.common.base.Preconditions.checkNotNull, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean removeOccurrences(com.google.common.collect.Multiset arg0, com.google.common.collect.Multiset arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multiset.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean equalsImpl(com.google.common.collect.Multiset arg0, java.lang.Object arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: com.google.common.collect.Multiset.size, com.google.common.collect.Multiset.entrySet, java.util.Set.size, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean addAllImpl(com.google.common.collect.Multiset arg0, java.util.Collection arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.Collection.isEmpty, com.google.common.collect.Multisets.cast, com.google.common.collect.Multiset.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean removeAllImpl(com.google.common.collect.Multiset arg0, java.util.Collection arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Multiset.elementSet, java.util.Set.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean retainAllImpl(com.google.common.collect.Multiset arg0, java.util.Collection arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multiset.elementSet, java.util.Set.retainAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int setCountImpl(com.google.common.collect.Multiset arg0, java.lang.Object arg1, int arg2) {
        // Байткод инструкций: 32
        // Строковые константы: "count"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.Multiset.count, com.google.common.collect.Multiset.add, com.google.common.collect.Multiset.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean setCountImpl(com.google.common.collect.Multiset arg0, java.lang.Object arg1, int arg2, int arg3) {
        // Байткод инструкций: 23
        // Строковые константы: "oldCount", "newCount"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.Multiset.count, com.google.common.collect.Multiset.setCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.Iterator iteratorImpl(com.google.common.collect.Multiset arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Multiset.entrySet, java.util.Set.iterator, com.google.common.collect.Multisets$MultisetIteratorImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Spliterator spliteratorImpl(com.google.common.collect.Multiset arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.Multiset.entrySet, java.util.Set.spliterator, java.util.Spliterator.characteristics, com.google.common.collect.Multiset.size, com.google.common.collect.CollectSpliterators.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int sizeImpl(com.google.common.collect.Multiset arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.Multiset.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Multiset$Entry.getCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.google.common.collect.Multiset cast(java.lang.Iterable arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMultiset copyHighestCountFirst(com.google.common.collect.Multiset arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Multiset.entrySet, com.google.common.collect.Ordering.immutableSortedCopy, com.google.common.collect.ImmutableMultiset.copyFromEntries
        // Доступ к полям: com.google.common.collect.Multisets.DECREASING_COUNT_ORDERING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Spliterator lambda$spliteratorImpl$0(com.google.common.collect.Multiset$Entry arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Multiset$Entry.getCount, com.google.common.collect.Multiset$Entry.getElement, java.util.Collections.nCopies, java.util.List.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
