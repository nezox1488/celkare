package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class TreeMultiset extends com.google.common.collect.AbstractSortedMultiset implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final transient com.google.common.collect.TreeMultiset$Reference rootReference;
    private final transient com.google.common.collect.GeneralRange range;
    private final transient com.google.common.collect.TreeMultiset$AvlNode header;
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.TreeMultiset create() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.TreeMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.TreeMultiset create(java.util.Comparator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.Ordering.natural, com.google.common.collect.TreeMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.TreeMultiset create(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.TreeMultiset.create, com.google.common.collect.Iterables.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    TreeMultiset(com.google.common.collect.TreeMultiset$Reference arg0, com.google.common.collect.GeneralRange arg1, com.google.common.collect.TreeMultiset$AvlNode arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.GeneralRange.comparator, com.google.common.collect.AbstractSortedMultiset.<init>
        // Доступ к полям: com.google.common.collect.TreeMultiset.rootReference, com.google.common.collect.TreeMultiset.range, com.google.common.collect.TreeMultiset.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    TreeMultiset(java.util.Comparator arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.<init>, com.google.common.collect.GeneralRange.all, com.google.common.collect.TreeMultiset$AvlNode.<init>, com.google.common.collect.TreeMultiset.successor, com.google.common.collect.TreeMultiset$Reference.<init>
        // Доступ к полям: com.google.common.collect.TreeMultiset.range, com.google.common.collect.TreeMultiset.header, com.google.common.collect.TreeMultiset.rootReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long aggregateForEntries(com.google.common.collect.TreeMultiset$Aggregate arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.collect.TreeMultiset$Reference.get, com.google.common.collect.TreeMultiset$Aggregate.treeAggregate, com.google.common.collect.GeneralRange.hasLowerBound, com.google.common.collect.TreeMultiset.aggregateBelowRange, com.google.common.collect.GeneralRange.hasUpperBound
        // Доступ к полям: com.google.common.collect.TreeMultiset.rootReference, com.google.common.collect.TreeMultiset.range
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long aggregateBelowRange(com.google.common.collect.TreeMultiset$Aggregate arg0, com.google.common.collect.TreeMultiset$AvlNode arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: com.google.common.collect.TreeMultiset.comparator, com.google.common.collect.GeneralRange.getLowerEndpoint, com.google.common.collect.TreeMultiset$AvlNode.access$500, java.util.Comparator.compare, com.google.common.collect.TreeMultiset$AvlNode.access$600 и другие...
        // Доступ к полям: com.google.common.collect.TreeMultiset.range, com.google.common.collect.TreeMultiset$4.$SwitchMap$com$google$common$collect$BoundType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long aggregateAboveRange(com.google.common.collect.TreeMultiset$Aggregate arg0, com.google.common.collect.TreeMultiset$AvlNode arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: com.google.common.collect.TreeMultiset.comparator, com.google.common.collect.GeneralRange.getUpperEndpoint, com.google.common.collect.TreeMultiset$AvlNode.access$500, java.util.Comparator.compare, com.google.common.collect.TreeMultiset$AvlNode.access$700 и другие...
        // Доступ к полям: com.google.common.collect.TreeMultiset.range, com.google.common.collect.TreeMultiset$4.$SwitchMap$com$google$common$collect$BoundType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int size() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.TreeMultiset.aggregateForEntries, com.google.common.primitives.Ints.saturatedCast
        // Доступ к полям: com.google.common.collect.TreeMultiset$Aggregate.SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int distinctElements() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.TreeMultiset.aggregateForEntries, com.google.common.primitives.Ints.saturatedCast
        // Доступ к полям: com.google.common.collect.TreeMultiset$Aggregate.DISTINCT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int count(java.lang.Object arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.collect.TreeMultiset$Reference.get, com.google.common.collect.GeneralRange.contains, com.google.common.collect.TreeMultiset.comparator, com.google.common.collect.TreeMultiset$AvlNode.count
        // Доступ к полям: com.google.common.collect.TreeMultiset.rootReference, com.google.common.collect.TreeMultiset.range
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int add(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 69
        // Строковые константы: "occurrences"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.TreeMultiset.count, com.google.common.collect.GeneralRange.contains, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.TreeMultiset$Reference.get и другие...
        // Доступ к полям: com.google.common.collect.TreeMultiset.range, com.google.common.collect.TreeMultiset.rootReference, com.google.common.collect.TreeMultiset.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 62
        // Строковые константы: "occurrences"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.TreeMultiset.count, com.google.common.collect.TreeMultiset$Reference.get, com.google.common.collect.GeneralRange.contains, com.google.common.collect.TreeMultiset.comparator и другие...
        // Доступ к полям: com.google.common.collect.TreeMultiset.rootReference, com.google.common.collect.TreeMultiset.range
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setCount(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 58
        // Строковые константы: "count"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.GeneralRange.contains, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.TreeMultiset$Reference.get, com.google.common.collect.TreeMultiset.add и другие...
        // Доступ к полям: com.google.common.collect.TreeMultiset.range, com.google.common.collect.TreeMultiset.rootReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean setCount(java.lang.Object arg0, int arg1, int arg2) {
        // Байткод инструкций: 64
        // Строковые константы: "newCount", "oldCount"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.GeneralRange.contains, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.TreeMultiset$Reference.get, com.google.common.collect.TreeMultiset.add и другие...
        // Доступ к полям: com.google.common.collect.TreeMultiset.range, com.google.common.collect.TreeMultiset.rootReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.google.common.collect.Multiset$Entry wrapEntry(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.TreeMultiset$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.TreeMultiset$AvlNode firstNode() {
        // Байткод инструкций: 72
        // Вызовы методов: com.google.common.collect.TreeMultiset$Reference.get, com.google.common.collect.GeneralRange.hasLowerBound, com.google.common.collect.GeneralRange.getLowerEndpoint, com.google.common.collect.TreeMultiset.comparator, com.google.common.collect.TreeMultiset$AvlNode.access$800 и другие...
        // Доступ к полям: com.google.common.collect.TreeMultiset.rootReference, com.google.common.collect.TreeMultiset.range, com.google.common.collect.BoundType.OPEN, com.google.common.collect.TreeMultiset.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.collect.TreeMultiset$AvlNode lastNode() {
        // Байткод инструкций: 72
        // Вызовы методов: com.google.common.collect.TreeMultiset$Reference.get, com.google.common.collect.GeneralRange.hasUpperBound, com.google.common.collect.GeneralRange.getUpperEndpoint, com.google.common.collect.TreeMultiset.comparator, com.google.common.collect.TreeMultiset$AvlNode.access$1000 и другие...
        // Доступ к полям: com.google.common.collect.TreeMultiset.rootReference, com.google.common.collect.TreeMultiset.range, com.google.common.collect.BoundType.OPEN, com.google.common.collect.TreeMultiset.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.TreeMultiset$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator descendingEntryIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.TreeMultiset$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset headMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.TreeMultiset.comparator, com.google.common.collect.GeneralRange.upTo, com.google.common.collect.GeneralRange.intersect, com.google.common.collect.TreeMultiset.<init>
        // Доступ к полям: com.google.common.collect.TreeMultiset.rootReference, com.google.common.collect.TreeMultiset.range, com.google.common.collect.TreeMultiset.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset tailMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.TreeMultiset.comparator, com.google.common.collect.GeneralRange.downTo, com.google.common.collect.GeneralRange.intersect, com.google.common.collect.TreeMultiset.<init>
        // Доступ к полям: com.google.common.collect.TreeMultiset.rootReference, com.google.common.collect.TreeMultiset.range, com.google.common.collect.TreeMultiset.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int distinctElements(com.google.common.collect.TreeMultiset$AvlNode arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.TreeMultiset$AvlNode.access$400
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void successor(com.google.common.collect.TreeMultiset$AvlNode arg0, com.google.common.collect.TreeMultiset$AvlNode arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.TreeMultiset$AvlNode.access$902, com.google.common.collect.TreeMultiset$AvlNode.access$1102
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void successor(com.google.common.collect.TreeMultiset$AvlNode arg0, com.google.common.collect.TreeMultiset$AvlNode arg1, com.google.common.collect.TreeMultiset$AvlNode arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.TreeMultiset.successor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, com.google.common.collect.TreeMultiset.elementSet, java.util.NavigableSet.comparator, java.io.ObjectOutputStream.writeObject, com.google.common.collect.Serialization.writeMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 47
        // Строковые константы: "comparator", "range", "rootReference" и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject, com.google.common.collect.Serialization.getFieldSetter, com.google.common.collect.Serialization$FieldSetter.set, com.google.common.collect.GeneralRange.all
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.SortedMultiset descendingMultiset() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.descendingMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.SortedMultiset subMultiset(java.lang.Object arg0, com.google.common.collect.BoundType arg1, java.lang.Object arg2, com.google.common.collect.BoundType arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.subMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry pollLastEntry() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.pollLastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry pollFirstEntry() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.pollFirstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry lastEntry() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.Multiset$Entry firstEntry() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.NavigableSet elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.retainAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractSortedMultiset.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.google.common.collect.TreeMultiset$AvlNode access$1200(com.google.common.collect.TreeMultiset arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.TreeMultiset.firstNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.GeneralRange access$1300(com.google.common.collect.TreeMultiset arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeMultiset.range
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Multiset$Entry access$1400(com.google.common.collect.TreeMultiset arg0, com.google.common.collect.TreeMultiset$AvlNode arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeMultiset.wrapEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.TreeMultiset$AvlNode access$1500(com.google.common.collect.TreeMultiset arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.TreeMultiset.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.TreeMultiset$AvlNode access$1600(com.google.common.collect.TreeMultiset arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.TreeMultiset.lastNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$1700(com.google.common.collect.TreeMultiset$AvlNode arg0, com.google.common.collect.TreeMultiset$AvlNode arg1, com.google.common.collect.TreeMultiset$AvlNode arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.TreeMultiset.successor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1800(com.google.common.collect.TreeMultiset$AvlNode arg0, com.google.common.collect.TreeMultiset$AvlNode arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.TreeMultiset.successor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
