package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/RegularImmutableMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class RegularImmutableMultiset extends com.google.common.collect.ImmutableMultiset {

    // ========== ПОЛЯ ==========
    static final com.google.common.collect.RegularImmutableMultiset EMPTY;
    private final transient com.google.common.collect.Multisets$ImmutableEntry[] entries;
    private final transient com.google.common.collect.Multisets$ImmutableEntry[] hashTable;
    private final transient int size;
    private final transient int hashCode;
    private transient com.google.common.collect.ImmutableSet elementSet;

    // ========== МЕТОДЫ ==========

    RegularImmutableMultiset(java.util.Collection arg0) {
        // Байткод инструкций: 148
        // Вызовы методов: com.google.common.collect.ImmutableMultiset.<init>, java.util.Collection.size, com.google.common.collect.ImmutableSet.of, com.google.common.collect.Hashing.closedTableSize, java.util.Collection.iterator и другие...
        // Доступ к полям: com.google.common.collect.RegularImmutableMultiset.entries, com.google.common.collect.RegularImmutableMultiset.hashTable, com.google.common.collect.RegularImmutableMultiset.size, com.google.common.collect.RegularImmutableMultiset.hashCode, com.google.common.collect.RegularImmutableMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isPartialView() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int count(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.google.common.collect.Hashing.smearedHash, com.google.common.collect.Multisets$ImmutableEntry.getElement, com.google.common.base.Objects.equal, com.google.common.collect.Multisets$ImmutableEntry.getCount, com.google.common.collect.Multisets$ImmutableEntry.nextInBucket
        // Доступ к полям: com.google.common.collect.RegularImmutableMultiset.hashTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.RegularImmutableMultiset.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.ImmutableSet elementSet() {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.RegularImmutableMultiset$ElementSet.<init>
        // Доступ к полям: com.google.common.collect.RegularImmutableMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.Multiset$Entry getEntry(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.collect.RegularImmutableMultiset.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.RegularImmutableMultiset.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Set elementSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularImmutableMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.Multisets$ImmutableEntry[] access$100(com.google.common.collect.RegularImmutableMultiset arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.RegularImmutableMultiset.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
