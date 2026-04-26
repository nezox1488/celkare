package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Multisets$FilteredMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Multisets$FilteredMultiset extends com.google.common.collect.AbstractMultiset {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.Multiset unfiltered;
    final com.google.common.base.Predicate predicate;

    // ========== МЕТОДЫ ==========

    Multisets$FilteredMultiset(com.google.common.collect.Multiset arg0, com.google.common.base.Predicate arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.AbstractMultiset.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Multisets$FilteredMultiset.unfiltered, com.google.common.collect.Multisets$FilteredMultiset.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.collect.UnmodifiableIterator iterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Multiset.iterator, com.google.common.collect.Iterators.filter
        // Доступ к полям: com.google.common.collect.Multisets$FilteredMultiset.unfiltered, com.google.common.collect.Multisets$FilteredMultiset.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createElementSet() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Multiset.elementSet, com.google.common.collect.Sets.filter
        // Доступ к полям: com.google.common.collect.Multisets$FilteredMultiset.unfiltered, com.google.common.collect.Multisets$FilteredMultiset.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createEntrySet() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Multiset.entrySet, com.google.common.collect.Multisets$FilteredMultiset$1.<init>, com.google.common.collect.Sets.filter
        // Доступ к полям: com.google.common.collect.Multisets$FilteredMultiset.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 5
        // Строковые константы: "should never be called"
        // Вызовы методов: java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int distinctElements() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multisets$FilteredMultiset.elementSet, java.util.Set.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int count(java.lang.Object arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.collect.Multiset.count, com.google.common.base.Predicate.apply
        // Доступ к полям: com.google.common.collect.Multisets$FilteredMultiset.unfiltered, com.google.common.collect.Multisets$FilteredMultiset.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int add(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "Element %s does not match pred..."
        // Вызовы методов: com.google.common.base.Predicate.apply, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.Multiset.add
        // Доступ к полям: com.google.common.collect.Multisets$FilteredMultiset.predicate, com.google.common.collect.Multisets$FilteredMultiset.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "occurrences"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, com.google.common.collect.Multisets$FilteredMultiset.count, com.google.common.collect.Multisets$FilteredMultiset.contains, com.google.common.collect.Multiset.remove
        // Доступ к полям: com.google.common.collect.Multisets$FilteredMultiset.unfiltered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multisets$FilteredMultiset.elementSet, java.util.Set.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multisets$FilteredMultiset.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
