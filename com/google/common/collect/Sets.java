package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Sets.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Sets {

    // ========== МЕТОДЫ ==========

    private Sets() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.collect.ImmutableSet immutableEnumSet(java.lang.Enum arg0, java.lang.Enum[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.EnumSet.of, com.google.common.collect.ImmutableEnumSet.asImmutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableSet immutableEnumSet(java.lang.Iterable arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.Collection.isEmpty, com.google.common.collect.ImmutableSet.of, java.util.EnumSet.copyOf, com.google.common.collect.ImmutableEnumSet.asImmutable, java.lang.Iterable.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toImmutableEnumSet() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.Sets$Accumulator.TO_IMMUTABLE_ENUM_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.EnumSet newEnumSet(java.lang.Iterable arg0, java.lang.Class arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.EnumSet.noneOf, com.google.common.collect.Iterables.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.HashSet newHashSet() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.HashSet newHashSet(java.lang.Object[] arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.Sets.newHashSetWithExpectedSize, java.util.Collections.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.HashSet newHashSetWithExpectedSize(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps.capacity, java.util.HashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.HashSet newHashSet(java.lang.Iterable arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Collections2.cast, java.util.HashSet.<init>, java.lang.Iterable.iterator, com.google.common.collect.Sets.newHashSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.HashSet newHashSet(java.util.Iterator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Sets.newHashSet, com.google.common.collect.Iterators.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set newConcurrentHashSet() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.<init>, java.util.Collections.newSetFromMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set newConcurrentHashSet(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Sets.newConcurrentHashSet, com.google.common.collect.Iterables.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.LinkedHashSet newLinkedHashSet() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.LinkedHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.LinkedHashSet newLinkedHashSetWithExpectedSize(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Maps.capacity, java.util.LinkedHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.LinkedHashSet newLinkedHashSet(java.lang.Iterable arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.Collections2.cast, java.util.LinkedHashSet.<init>, com.google.common.collect.Sets.newLinkedHashSet, com.google.common.collect.Iterables.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.TreeSet newTreeSet() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.TreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.TreeSet newTreeSet(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.Sets.newTreeSet, com.google.common.collect.Iterables.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.TreeSet newTreeSet(java.util.Comparator arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.TreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set newIdentityHashSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps.newIdentityHashMap, java.util.Collections.newSetFromMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.CopyOnWriteArraySet newCopyOnWriteArraySet() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.CopyOnWriteArraySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.CopyOnWriteArraySet newCopyOnWriteArraySet(java.lang.Iterable arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Collections2.cast, com.google.common.collect.Lists.newArrayList, java.util.concurrent.CopyOnWriteArraySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.EnumSet complementOf(java.util.Collection arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "collection is empty; use the o..."
        // Вызовы методов: java.util.EnumSet.complementOf, java.util.Collection.isEmpty, com.google.common.base.Preconditions.checkArgument, java.util.Collection.iterator, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.EnumSet complementOf(java.util.Collection arg0, java.lang.Class arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.EnumSet.complementOf, com.google.common.collect.Sets.makeComplementByHand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.EnumSet makeComplementByHand(java.util.Collection arg0, java.lang.Class arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.EnumSet.allOf, java.util.EnumSet.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set newSetFromMap(java.util.Map arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.Collections.newSetFromMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Sets$SetView union(java.util.Set arg0, java.util.Set arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "set1", "set2"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Sets.difference, com.google.common.collect.Sets$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Sets$SetView intersection(java.util.Set arg0, java.util.Set arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "set1", "set2"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Predicates.in, com.google.common.collect.Sets$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Sets$SetView difference(java.util.Set arg0, java.util.Set arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "set1", "set2"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Predicates.in, com.google.common.base.Predicates.not, com.google.common.collect.Sets$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.Sets$SetView symmetricDifference(java.util.Set arg0, java.util.Set arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "set1", "set2"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Sets$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set filter(java.util.Set arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: com.google.common.collect.Sets.filter, com.google.common.base.Predicates.and, com.google.common.collect.Sets$FilteredSet.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Sets$FilteredSet.predicate, com.google.common.collect.Sets$FilteredSet.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.SortedSet filter(java.util.SortedSet arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.base.Predicates.and, com.google.common.collect.Sets$FilteredSortedSet.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Sets$FilteredSet.predicate, com.google.common.collect.Sets$FilteredSet.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.NavigableSet filter(java.util.NavigableSet arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.base.Predicates.and, com.google.common.collect.Sets$FilteredNavigableSet.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Sets$FilteredSet.predicate, com.google.common.collect.Sets$FilteredSet.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set cartesianProduct(java.util.List arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets$CartesianSet.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set cartesianProduct(java.util.Set[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Arrays.asList, com.google.common.collect.Sets.cartesianProduct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set powerSet(java.util.Set arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Sets$PowerSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int hashCodeImpl(java.util.Set arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean equalsImpl(java.util.Set arg0, java.lang.Object arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Set.size, java.util.Set.containsAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.NavigableSet unmodifiableNavigableSet(java.util.NavigableSet arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Sets$UnmodifiableNavigableSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.NavigableSet synchronizedNavigableSet(java.util.NavigableSet arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Synchronized.navigableSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean removeAllImpl(java.util.Set arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Set.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean removeAllImpl(java.util.Set arg0, java.util.Collection arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multiset.elementSet, java.util.Collection.size, java.util.Set.size, java.util.Set.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.NavigableSet subSet(java.util.NavigableSet arg0, com.google.common.collect.Range arg1) {
        // Байткод инструкций: 101
        // Строковые константы: "set is using a custom comparat..."
        // Вызовы методов: java.util.NavigableSet.comparator, com.google.common.collect.Ordering.natural, com.google.common.collect.Range.hasLowerBound, com.google.common.collect.Range.hasUpperBound, com.google.common.collect.Range.lowerEndpoint и другие...
        // Доступ к полям: com.google.common.collect.BoundType.CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
