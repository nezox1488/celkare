package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/RegularContiguousSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class RegularContiguousSet extends com.google.common.collect.ContiguousSet {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.Range range;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    RegularContiguousSet(com.google.common.collect.Range arg0, com.google.common.collect.DiscreteDomain arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ContiguousSet.<init>
        // Доступ к полям: com.google.common.collect.RegularContiguousSet.range
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.google.common.collect.ContiguousSet intersectionInCurrentDomain(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Range.isConnected, com.google.common.collect.Range.intersection, com.google.common.collect.ContiguousSet.create, com.google.common.collect.EmptyContiguousSet.<init>
        // Доступ к полям: com.google.common.collect.RegularContiguousSet.range, com.google.common.collect.RegularContiguousSet.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ContiguousSet headSetImpl(java.lang.Comparable arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.BoundType.forBoolean, com.google.common.collect.Range.upTo, com.google.common.collect.RegularContiguousSet.intersectionInCurrentDomain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ContiguousSet subSetImpl(java.lang.Comparable arg0, boolean arg1, java.lang.Comparable arg2, boolean arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Comparable.compareTo, com.google.common.collect.EmptyContiguousSet.<init>, com.google.common.collect.BoundType.forBoolean, com.google.common.collect.Range.range, com.google.common.collect.RegularContiguousSet.intersectionInCurrentDomain
        // Доступ к полям: com.google.common.collect.RegularContiguousSet.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ContiguousSet tailSetImpl(java.lang.Comparable arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.BoundType.forBoolean, com.google.common.collect.Range.downTo, com.google.common.collect.RegularContiguousSet.intersectionInCurrentDomain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int indexOf(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.RegularContiguousSet.contains, com.google.common.collect.RegularContiguousSet.first, com.google.common.collect.DiscreteDomain.distance
        // Доступ к полям: com.google.common.collect.RegularContiguousSet.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.UnmodifiableIterator iterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.RegularContiguousSet.first, com.google.common.collect.RegularContiguousSet$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.UnmodifiableIterator descendingIterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.RegularContiguousSet.last, com.google.common.collect.RegularContiguousSet$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean equalsOrThrow(java.lang.Comparable arg0, java.lang.Comparable arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.Range.compareOrThrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isPartialView() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Comparable first() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Cut.leastValueAbove
        // Доступ к полям: com.google.common.collect.RegularContiguousSet.range, com.google.common.collect.Range.lowerBound, com.google.common.collect.RegularContiguousSet.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Comparable last() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Cut.greatestValueBelow
        // Доступ к полям: com.google.common.collect.RegularContiguousSet.range, com.google.common.collect.Range.upperBound, com.google.common.collect.RegularContiguousSet.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 21
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: com.google.common.collect.RegularContiguousSet.first, com.google.common.collect.RegularContiguousSet.last, com.google.common.collect.DiscreteDomain.distance
        // Доступ к полям: com.google.common.collect.RegularContiguousSet.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Range.contains
        // Доступ к полям: com.google.common.collect.RegularContiguousSet.range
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
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.ContiguousSet intersection(com.google.common.collect.ContiguousSet arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.Object.equals, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.ContiguousSet.isEmpty, com.google.common.collect.Ordering.natural
        // Доступ к полям: com.google.common.collect.RegularContiguousSet.domain, com.google.common.collect.ContiguousSet.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Range range() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.RegularContiguousSet.range
        // Доступ к полям: com.google.common.collect.BoundType.CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Range range(com.google.common.collect.BoundType arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.Cut.withLowerBoundType, com.google.common.collect.Cut.withUpperBoundType, com.google.common.collect.Range.create
        // Доступ к полям: com.google.common.collect.RegularContiguousSet.range, com.google.common.collect.Range.lowerBound, com.google.common.collect.RegularContiguousSet.domain, com.google.common.collect.Range.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.equals, com.google.common.collect.RegularContiguousSet.first, com.google.common.collect.RegularContiguousSet.last, com.google.common.collect.ContiguousSet.equals
        // Доступ к полям: com.google.common.collect.RegularContiguousSet.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets.hashCodeImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.RegularContiguousSet$SerializedForm.<init>
        // Доступ к полям: com.google.common.collect.RegularContiguousSet.range, com.google.common.collect.RegularContiguousSet.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object last() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularContiguousSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object first() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularContiguousSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSortedSet tailSetImpl(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.RegularContiguousSet.tailSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSortedSet subSetImpl(java.lang.Object arg0, boolean arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.RegularContiguousSet.subSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSortedSet headSetImpl(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.RegularContiguousSet.headSetImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator descendingIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularContiguousSet.descendingIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularContiguousSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$000(java.lang.Comparable arg0, java.lang.Comparable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.RegularContiguousSet.equalsOrThrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
