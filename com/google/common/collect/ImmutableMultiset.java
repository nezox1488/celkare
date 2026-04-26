package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ImmutableMultiset extends com.google.common.collect.ImmutableCollection implements com.google.common.collect.Multiset {

    // ========== ПОЛЯ ==========
    private transient com.google.common.collect.ImmutableList asList;
    private transient com.google.common.collect.ImmutableSet entrySet;

    // ========== МЕТОДЫ ==========

    public static java.util.stream.Collector toImmutableMultiset() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.function.Function.identity, com.google.common.collect.ImmutableMultiset.toImmutableMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.stream.Collector toImmutableMultiset(java.util.function.Function arg0, java.util.function.ToIntFunction arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.Collector.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMultiset method7() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.RegularImmutableMultiset.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMultiset method7(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.copyFromElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMultiset method7(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.copyFromElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMultiset method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.copyFromElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMultiset method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.copyFromElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMultiset method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.copyFromElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMultiset method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object[] arg6) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.ImmutableMultiset$Builder.<init>, com.google.common.collect.ImmutableMultiset$Builder.add, com.google.common.collect.ImmutableMultiset$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMultiset copyOf(java.lang.Object[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.copyFromElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMultiset copyOf(java.lang.Iterable arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.isPartialView, com.google.common.collect.Multisets.cast, com.google.common.collect.LinkedHashMultiset.create, com.google.common.collect.Multiset.entrySet, com.google.common.collect.ImmutableMultiset.copyFromEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableMultiset copyFromElements(java.lang.Object[] arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.LinkedHashMultiset.create, java.util.Collections.addAll, com.google.common.collect.Multiset.entrySet, com.google.common.collect.ImmutableMultiset.copyFromEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableMultiset copyFromEntries(java.util.Collection arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.isEmpty, com.google.common.collect.ImmutableMultiset.of, com.google.common.collect.RegularImmutableMultiset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMultiset copyOf(java.util.Iterator arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.LinkedHashMultiset.create, com.google.common.collect.Iterators.addAll, com.google.common.collect.Multiset.entrySet, com.google.common.collect.ImmutableMultiset.copyFromEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ImmutableMultiset() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.UnmodifiableIterator iterator() {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.entrySet, com.google.common.collect.ImmutableSet.iterator, com.google.common.collect.ImmutableMultiset$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableList asList() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.createAsList
        // Доступ к полям: com.google.common.collect.ImmutableMultiset.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableList createAsList() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.isEmpty, com.google.common.collect.ImmutableList.of, com.google.common.collect.ImmutableMultiset.toArray, com.google.common.collect.RegularImmutableAsList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int add(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int setCount(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean setCount(java.lang.Object arg0, int arg1, int arg2) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int copyIntoArray(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.entrySet, com.google.common.collect.ImmutableSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Multiset$Entry.getCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multisets.equalsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.entrySet, com.google.common.collect.Sets.hashCodeImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.entrySet, com.google.common.collect.ImmutableSet.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.google.common.collect.ImmutableSet elementSet();

    public com.google.common.collect.ImmutableSet entrySet() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.createEntrySet
        // Доступ к полям: com.google.common.collect.ImmutableMultiset.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final com.google.common.collect.ImmutableSet createEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.isEmpty, com.google.common.collect.ImmutableSet.of, com.google.common.collect.ImmutableMultiset$EntrySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.google.common.collect.Multiset$Entry getEntry(int arg0);

    java.lang.Object writeReplace() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableMultiset$SerializedForm.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableMultiset$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableMultiset$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.ImmutableMultiset lambda$toImmutableMultiset$3(com.google.common.collect.Multiset arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multiset.entrySet, com.google.common.collect.ImmutableMultiset.copyFromEntries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.collect.Multiset lambda$toImmutableMultiset$2(com.google.common.collect.Multiset arg0, com.google.common.collect.Multiset arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multiset.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$toImmutableMultiset$1(java.util.function.Function arg0, java.util.function.ToIntFunction arg1, com.google.common.collect.Multiset arg2, java.lang.Object arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.function.Function.apply, java.util.function.ToIntFunction.applyAsInt, com.google.common.collect.Multiset.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int lambda$toImmutableMultiset$0(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
