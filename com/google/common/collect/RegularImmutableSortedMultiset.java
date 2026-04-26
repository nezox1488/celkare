package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/RegularImmutableSortedMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class RegularImmutableSortedMultiset extends com.google.common.collect.ImmutableSortedMultiset {

    // ========== ПОЛЯ ==========
    private static final long[] ZERO_CUMULATIVE_COUNTS;
    static final com.google.common.collect.ImmutableSortedMultiset NATURAL_EMPTY_MULTISET;
    private final transient com.google.common.collect.RegularImmutableSortedSet elementSet;
    private final transient long[] cumulativeCounts;
    private final transient int offset;
    private final transient int length;

    // ========== МЕТОДЫ ==========

    RegularImmutableSortedMultiset(java.util.Comparator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.ImmutableSortedMultiset.<init>, com.google.common.collect.ImmutableSortedSet.emptySet
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedMultiset.elementSet, com.google.common.collect.RegularImmutableSortedMultiset.ZERO_CUMULATIVE_COUNTS, com.google.common.collect.RegularImmutableSortedMultiset.cumulativeCounts, com.google.common.collect.RegularImmutableSortedMultiset.offset, com.google.common.collect.RegularImmutableSortedMultiset.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    RegularImmutableSortedMultiset(com.google.common.collect.RegularImmutableSortedSet arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableSortedMultiset.<init>
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedMultiset.elementSet, com.google.common.collect.RegularImmutableSortedMultiset.cumulativeCounts, com.google.common.collect.RegularImmutableSortedMultiset.offset, com.google.common.collect.RegularImmutableSortedMultiset.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getCount(int arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedMultiset.cumulativeCounts, com.google.common.collect.RegularImmutableSortedMultiset.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.google.common.collect.Multiset$Entry getEntry(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.asList, com.google.common.collect.ImmutableList.get, com.google.common.collect.RegularImmutableSortedMultiset.getCount, com.google.common.collect.Multisets.immutableEntry
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachEntry(java.util.function.ObjIntConsumer arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.RegularImmutableSortedMultiset.size, com.google.common.collect.RegularImmutableSortedSet.asList, com.google.common.collect.ImmutableList.get, com.google.common.collect.RegularImmutableSortedMultiset.getCount
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.Multiset$Entry firstEntry() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedMultiset.isEmpty, com.google.common.collect.RegularImmutableSortedMultiset.getEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry lastEntry() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedMultiset.isEmpty, com.google.common.collect.RegularImmutableSortedMultiset.getEntry
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedMultiset.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int count(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedSet.indexOf, com.google.common.collect.RegularImmutableSortedMultiset.getCount
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.primitives.Ints.saturatedCast
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedMultiset.cumulativeCounts, com.google.common.collect.RegularImmutableSortedMultiset.offset, com.google.common.collect.RegularImmutableSortedMultiset.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.ImmutableSortedSet elementSet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedMultiset headMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.RegularImmutableSortedSet.headIndex, com.google.common.collect.RegularImmutableSortedMultiset.getSubMultiset
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedMultiset.elementSet, com.google.common.collect.BoundType.CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSortedMultiset tailMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.RegularImmutableSortedSet.tailIndex, com.google.common.collect.RegularImmutableSortedMultiset.getSubMultiset
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedMultiset.elementSet, com.google.common.collect.BoundType.CLOSED, com.google.common.collect.RegularImmutableSortedMultiset.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSortedMultiset getSubMultiset(int arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndexes, com.google.common.collect.RegularImmutableSortedMultiset.comparator, com.google.common.collect.RegularImmutableSortedMultiset.emptyMultiset, com.google.common.collect.RegularImmutableSortedSet.getSubSet, com.google.common.collect.RegularImmutableSortedMultiset.<init>
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedMultiset.length, com.google.common.collect.RegularImmutableSortedMultiset.elementSet, com.google.common.collect.RegularImmutableSortedMultiset.cumulativeCounts, com.google.common.collect.RegularImmutableSortedMultiset.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isPartialView() {
        // Байткод инструкций: 18
        // Доступ к полям: com.google.common.collect.RegularImmutableSortedMultiset.offset, com.google.common.collect.RegularImmutableSortedMultiset.length, com.google.common.collect.RegularImmutableSortedMultiset.cumulativeCounts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.SortedMultiset tailMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedMultiset.tailMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset headMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedMultiset.headMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularImmutableSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
