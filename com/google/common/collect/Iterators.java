package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Iterators.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Iterators {

    // ========== ПОЛЯ ==========
    static final com.google.common.collect.UnmodifiableListIterator EMPTY_LIST_ITERATOR;
    private static final java.util.Iterator EMPTY_MODIFIABLE_ITERATOR;

    // ========== МЕТОДЫ ==========

    private Iterators() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.UnmodifiableIterator emptyIterator() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.collect.Iterators.emptyListIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.UnmodifiableListIterator emptyListIterator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.Iterators.EMPTY_LIST_ITERATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Iterator emptyModifiableIterator() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.Iterators.EMPTY_MODIFIABLE_ITERATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.UnmodifiableIterator unmodifiableIterator(java.util.Iterator arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterators$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.UnmodifiableIterator unmodifiableIterator(com.google.common.collect.UnmodifiableIterator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int size(java.util.Iterator arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.primitives.Ints.saturatedCast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean contains(java.util.Iterator arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Predicates.equalTo, com.google.common.collect.Iterators.any
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean removeAll(java.util.Iterator arg0, java.util.Collection arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Predicates.in, com.google.common.collect.Iterators.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean removeIf(java.util.Iterator arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Predicate.apply, java.util.Iterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean retainAll(java.util.Iterator arg0, java.util.Collection arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Predicates.in, com.google.common.base.Predicates.not, com.google.common.collect.Iterators.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean elementsEqual(java.util.Iterator arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Objects.equal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String toString(java.util.Iterator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.base.Joiner.appendTo, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.collect.Collections2.STANDARD_JOINER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getOnlyElement(java.util.Iterator arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "expected one element but was: ...", ", ", ", ..."
        // Вызовы методов: java.util.Iterator.next, java.util.Iterator.hasNext, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getOnlyElement(java.util.Iterator arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Iterator.hasNext, com.google.common.collect.Iterators.getOnlyElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] toArray(java.util.Iterator arg0, java.lang.Class arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Lists.newArrayList, com.google.common.collect.Iterables.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean addAll(java.util.Collection arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Collection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int frequency(java.util.Iterator arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Predicates.equalTo, com.google.common.collect.Iterators.filter, com.google.common.collect.Iterators.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.util.Iterator cycle(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterators$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Iterator cycle(java.lang.Object[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Lists.newArrayList, com.google.common.collect.Iterators.cycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Iterator concat(java.util.Iterator arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ConsumingQueueIterator.<init>, com.google.common.collect.Iterators.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Iterator concat(java.util.Iterator arg0, java.util.Iterator arg1, java.util.Iterator arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ConsumingQueueIterator.<init>, com.google.common.collect.Iterators.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Iterator concat(java.util.Iterator arg0, java.util.Iterator arg1, java.util.Iterator arg2, java.util.Iterator arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ConsumingQueueIterator.<init>, com.google.common.collect.Iterators.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Iterator concat(java.util.Iterator[] arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ConsumingQueueIterator.<init>, com.google.common.collect.Iterators.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Iterator concat(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Iterators$ConcatenatedIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.UnmodifiableIterator partition(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Iterators.partitionImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.UnmodifiableIterator paddedPartition(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Iterators.partitionImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.UnmodifiableIterator partitionImpl(java.util.Iterator arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.Iterators$5.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.UnmodifiableIterator filter(java.util.Iterator arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterators$6.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.UnmodifiableIterator filter(java.util.Iterator arg0, java.lang.Class arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Predicates.instanceOf, com.google.common.collect.Iterators.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean any(java.util.Iterator arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.Iterators.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean all(java.util.Iterator arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Predicate.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Object find(java.util.Iterator arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Iterators.filter, com.google.common.collect.UnmodifiableIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object find(java.util.Iterator arg0, com.google.common.base.Predicate arg1, java.lang.Object arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Iterators.filter, com.google.common.collect.Iterators.getNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Optional tryFind(java.util.Iterator arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Iterators.filter, com.google.common.collect.UnmodifiableIterator.hasNext, com.google.common.collect.UnmodifiableIterator.next, com.google.common.base.Optional.of, com.google.common.base.Optional.absent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int indexOf(java.util.Iterator arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "predicate"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Predicate.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.util.Iterator transform(java.util.Iterator arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterators$7.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object get(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "position (", ") must be less than the number...", ")"
        // Вызовы методов: com.google.common.collect.Iterators.checkNonnegative, com.google.common.collect.Iterators.advance, java.util.Iterator.hasNext, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void checkNonnegative(int arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "position (", ") must not be negative"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object get(java.util.Iterator arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.Iterators.checkNonnegative, com.google.common.collect.Iterators.advance, com.google.common.collect.Iterators.getNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getNext(java.util.Iterator arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getLast(java.util.Iterator arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Iterator.next, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getLast(java.util.Iterator arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Iterator.hasNext, com.google.common.collect.Iterators.getLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int advance(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "numberToAdvance must be nonneg..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.util.Iterator limit(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "limit is negative"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.Iterators$8.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Iterator consumingIterator(java.util.Iterator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterators$9.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object pollNext(java.util.Iterator arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Iterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void clear(java.util.Iterator arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Iterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.collect.UnmodifiableIterator forArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Iterators.forArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.UnmodifiableListIterator forArray(java.lang.Object[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.base.Preconditions.checkPositionIndexes, com.google.common.base.Preconditions.checkPositionIndex, com.google.common.collect.Iterators.emptyListIterator, com.google.common.collect.Iterators$10.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.UnmodifiableIterator singletonIterator(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Iterators$11.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.UnmodifiableIterator forEnumeration(java.util.Enumeration arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterators$12.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Enumeration asEnumeration(java.util.Iterator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterators$13.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.PeekingIterator peekingIterator(java.util.Iterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Iterators$PeekingImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.PeekingIterator peekingIterator(com.google.common.collect.PeekingIterator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.UnmodifiableIterator mergeSorted(java.lang.Iterable arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "iterators", "comparator"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterators$MergingIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.ListIterator cast(java.util.Iterator arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
