package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/FluentIterable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class FluentIterable implements java.lang.Iterable {

    // ========== ПОЛЯ ==========
    private final com.google.common.base.Optional iterableDelegate;

    // ========== МЕТОДЫ ==========

    protected FluentIterable() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Optional.absent
        // Доступ к полям: com.google.common.collect.FluentIterable.iterableDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    FluentIterable(java.lang.Iterable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Optional.fromNullable
        // Доступ к полям: com.google.common.collect.FluentIterable.iterableDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Iterable getDelegate() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Optional.or
        // Доступ к полям: com.google.common.collect.FluentIterable.iterableDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.FluentIterable from(java.lang.Iterable arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.FluentIterable$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.FluentIterable from(java.lang.Object[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Arrays.asList, com.google.common.collect.FluentIterable.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.FluentIterable from(com.google.common.collect.FluentIterable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.FluentIterable concat(java.lang.Iterable arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableList.of, com.google.common.collect.FluentIterable.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.FluentIterable concat(java.lang.Iterable arg0, java.lang.Iterable arg1, java.lang.Iterable arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableList.of, com.google.common.collect.FluentIterable.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.FluentIterable concat(java.lang.Iterable arg0, java.lang.Iterable arg1, java.lang.Iterable arg2, java.lang.Iterable arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableList.of, com.google.common.collect.FluentIterable.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.FluentIterable concat(java.lang.Iterable[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.copyOf, com.google.common.collect.FluentIterable.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.FluentIterable concat(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.FluentIterable$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.FluentIterable method7() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableList.of, com.google.common.collect.FluentIterable.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.FluentIterable method7(java.lang.Object[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Lists.newArrayList, com.google.common.collect.FluentIterable.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.FluentIterable method7(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Lists.asList, com.google.common.collect.FluentIterable.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.google.common.collect.FluentIterable cycle() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.cycle, com.google.common.collect.FluentIterable.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.FluentIterable append(java.lang.Iterable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.FluentIterable.concat, com.google.common.collect.FluentIterable.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.FluentIterable append(java.lang.Object[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, java.util.Arrays.asList, com.google.common.collect.FluentIterable.concat, com.google.common.collect.FluentIterable.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.FluentIterable filter(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.filter, com.google.common.collect.FluentIterable.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.FluentIterable filter(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.filter, com.google.common.collect.FluentIterable.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean anyMatch(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.any
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean allMatch(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.all
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.google.common.base.Optional firstMatch(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.tryFind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.FluentIterable transform(com.google.common.base.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.transform, com.google.common.collect.FluentIterable.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.FluentIterable transformAndConcat(com.google.common.base.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.FluentIterable.transform, com.google.common.collect.FluentIterable.concat, com.google.common.collect.FluentIterable.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.base.Optional first() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Optional.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.base.Optional last() {
        // Байткод инструкций: 55
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, java.util.List.isEmpty, com.google.common.base.Optional.absent, java.util.List.size, java.util.List.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.FluentIterable skip(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.skip, com.google.common.collect.FluentIterable.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.FluentIterable limit(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.limit, com.google.common.collect.FluentIterable.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isEmpty() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, java.lang.Iterable.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.google.common.collect.ImmutableList toList() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.ImmutableList.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.ImmutableList toSortedList(java.util.Comparator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Ordering.from, com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Ordering.immutableSortedCopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.ImmutableSet toSet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.ImmutableSet.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.ImmutableSortedSet toSortedSet(java.util.Comparator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.ImmutableSortedSet.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.ImmutableMultiset toMultiset() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.ImmutableMultiset.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.ImmutableMap toMap(com.google.common.base.Function arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Maps.toMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.ImmutableListMultimap index(com.google.common.base.Function arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Multimaps.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.ImmutableMap uniqueIndex(com.google.common.base.Function arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Maps.uniqueIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object[] toArray(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.Collection copyInto(java.util.Collection arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Collections2.cast, java.util.Collection.addAll, java.lang.Iterable.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String join(com.google.common.base.Joiner arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Joiner.join
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object get(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Iterables.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.stream.Stream stream() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.FluentIterable.getDelegate, com.google.common.collect.Streams.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
