package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Multimaps$CustomSortedSetMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Multimaps$CustomSortedSetMultimap extends com.google.common.collect.AbstractSortedSetMultimap {

    // ========== ПОЛЯ ==========
    transient com.google.common.base.Supplier factory;
    transient java.util.Comparator valueComparator;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Multimaps$CustomSortedSetMultimap(java.util.Map arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.AbstractSortedSetMultimap.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Supplier.get, java.util.SortedSet.comparator
        // Доступ к полям: com.google.common.collect.Multimaps$CustomSortedSetMultimap.factory, com.google.common.collect.Multimaps$CustomSortedSetMultimap.valueComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.SortedSet createCollection() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Supplier.get
        // Доступ к полям: com.google.common.collect.Multimaps$CustomSortedSetMultimap.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator valueComparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Multimaps$CustomSortedSetMultimap.valueComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeObject, com.google.common.collect.Multimaps$CustomSortedSetMultimap.backingMap
        // Доступ к полям: com.google.common.collect.Multimaps$CustomSortedSetMultimap.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject, com.google.common.base.Supplier.get, java.util.SortedSet.comparator, com.google.common.collect.Multimaps$CustomSortedSetMultimap.setMap
        // Доступ к полям: com.google.common.collect.Multimaps$CustomSortedSetMultimap.factory, com.google.common.collect.Multimaps$CustomSortedSetMultimap.valueComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Set createCollection() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multimaps$CustomSortedSetMultimap.createCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection createCollection() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multimaps$CustomSortedSetMultimap.createCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
