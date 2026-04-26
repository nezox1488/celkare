package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Iterables.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Iterables {

    // ========== МЕТОДЫ ==========

    private Iterables() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Iterable unmodifiableIterable(java.lang.Iterable arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterables$UnmodifiableIterable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable unmodifiableIterable(com.google.common.collect.ImmutableCollection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int size(java.lang.Iterable arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Collection.size, java.lang.Iterable.iterator, com.google.common.collect.Iterators.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean contains(java.lang.Iterable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Collections2.safeContains, java.lang.Iterable.iterator, com.google.common.collect.Iterators.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean removeAll(java.lang.Iterable arg0, java.util.Collection arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Collection.removeAll, java.lang.Iterable.iterator, com.google.common.collect.Iterators.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean retainAll(java.lang.Iterable arg0, java.util.Collection arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Collection.retainAll, java.lang.Iterable.iterator, com.google.common.collect.Iterators.retainAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean removeIf(java.lang.Iterable arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Collection.removeIf, java.lang.Iterable.iterator, com.google.common.collect.Iterators.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.Object removeFirstMatching(java.lang.Iterable arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Predicate.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean elementsEqual(java.lang.Iterable arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Collection.size, java.lang.Iterable.iterator, com.google.common.collect.Iterators.elementsEqual
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Iterators.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getOnlyElement(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Iterators.getOnlyElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getOnlyElement(java.lang.Iterable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Iterators.getOnlyElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] toArray(java.lang.Iterable arg0, java.lang.Class arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ObjectArrays.newArray, com.google.common.collect.Iterables.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] toArray(java.lang.Iterable arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Iterables.castOrCopyToCollection, java.util.Collection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] toArray(java.lang.Iterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Iterables.castOrCopyToCollection, java.util.Collection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Collection castOrCopyToCollection(java.lang.Iterable arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Lists.newArrayList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean addAll(java.util.Collection arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.Collections2.cast, java.util.Collection.addAll, com.google.common.base.Preconditions.checkNotNull, java.lang.Iterable.iterator, com.google.common.collect.Iterators.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int frequency(java.lang.Iterable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.collect.Multiset.count, java.util.Set.contains, java.lang.Iterable.iterator, com.google.common.collect.Iterators.frequency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.Iterable cycle(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterables$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable cycle(java.lang.Object[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Lists.newArrayList, com.google.common.collect.Iterables.cycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable concat(java.lang.Iterable arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FluentIterable.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable concat(java.lang.Iterable arg0, java.lang.Iterable arg1, java.lang.Iterable arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FluentIterable.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable concat(java.lang.Iterable arg0, java.lang.Iterable arg1, java.lang.Iterable arg2, java.lang.Iterable arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.FluentIterable.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable concat(java.lang.Iterable[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.collect.Iterables.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable concat(java.lang.Iterable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.FluentIterable.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable partition(java.lang.Iterable arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.Iterables$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable paddedPartition(java.lang.Iterable arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.Iterables$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable filter(java.lang.Iterable arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterables$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable filter(java.lang.Iterable arg0, java.lang.Class arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterables$5.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean any(java.lang.Iterable arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Iterators.any
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean all(java.lang.Iterable arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Iterators.all
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Object find(java.lang.Iterable arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Iterators.find
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object find(java.lang.Iterable arg0, com.google.common.base.Predicate arg1, java.lang.Object arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Iterators.find
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Optional tryFind(java.lang.Iterable arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Iterators.tryFind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int indexOf(java.lang.Iterable arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Iterators.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.Iterable transform(java.lang.Iterable arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterables$6.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object get(java.lang.Iterable arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.List.get, java.lang.Iterable.iterator, com.google.common.collect.Iterators.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object get(java.lang.Iterable arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterators.checkNonnegative, com.google.common.collect.Lists.cast, java.util.List.size, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getFirst(java.lang.Iterable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.collect.Iterators.getNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getLast(java.lang.Iterable arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.isEmpty, java.util.NoSuchElementException.<init>, com.google.common.collect.Iterables.getLastInNonemptyList, java.lang.Iterable.iterator, com.google.common.collect.Iterators.getLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getLast(java.lang.Iterable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.Collections2.cast, java.util.Collection.isEmpty, com.google.common.collect.Lists.cast, com.google.common.collect.Iterables.getLastInNonemptyList, java.lang.Iterable.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object getLastInNonemptyList(java.util.List arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.List.size, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable skip(java.lang.Iterable arg0, int arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "number to skip cannot be negat..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.Iterables$7.<init>, com.google.common.collect.Iterables$8.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable limit(java.lang.Iterable arg0, int arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "limit is negative"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.Iterables$9.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Iterable consumingIterable(java.lang.Iterable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.Iterables$10.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterables$11.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isEmpty(java.lang.Iterable arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Collection.isEmpty, java.lang.Iterable.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Iterable mergeSorted(java.lang.Iterable arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "iterables", "comparator"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterables$12.<init>, com.google.common.collect.Iterables$UnmodifiableIterable.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Function toIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Iterables$13.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
