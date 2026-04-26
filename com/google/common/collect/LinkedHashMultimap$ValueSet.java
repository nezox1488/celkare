package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/LinkedHashMultimap$ValueSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LinkedHashMultimap$ValueSet extends com.google.common.collect.Sets$ImprovedAbstractSet implements com.google.common.collect.LinkedHashMultimap$ValueSetLink {

    // ========== ПОЛЯ ==========
    private final java.lang.Object key;
    com.google.common.collect.LinkedHashMultimap$ValueEntry[] hashTable;
    private int size;
    private int modCount;
    private com.google.common.collect.LinkedHashMultimap$ValueSetLink firstEntry;
    private com.google.common.collect.LinkedHashMultimap$ValueSetLink lastEntry;
    final com.google.common.collect.LinkedHashMultimap this$0;

    // ========== МЕТОДЫ ==========

    LinkedHashMultimap$ValueSet(com.google.common.collect.LinkedHashMultimap arg0, java.lang.Object arg1, int arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.collect.Sets$ImprovedAbstractSet.<init>, com.google.common.collect.Hashing.closedTableSize
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.this$0, com.google.common.collect.LinkedHashMultimap$ValueSet.size, com.google.common.collect.LinkedHashMultimap$ValueSet.modCount, com.google.common.collect.LinkedHashMultimap$ValueSet.key, com.google.common.collect.LinkedHashMultimap$ValueSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int mask() {
        // Байткод инструкций: 6
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.hashTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.LinkedHashMultimap$ValueSetLink getPredecessorInValueSet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.LinkedHashMultimap$ValueSetLink getSuccessorInValueSet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPredecessorInValueSet(com.google.common.collect.LinkedHashMultimap$ValueSetLink arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSuccessorInValueSet(com.google.common.collect.LinkedHashMultimap$ValueSetLink arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$ValueSet$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.LinkedHashMultimap$ValueEntry.getValue, java.util.function.Consumer.accept, com.google.common.collect.LinkedHashMultimap$ValueSetLink.getSuccessorInValueSet
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.collect.Hashing.smearedHash, com.google.common.collect.LinkedHashMultimap$ValueSet.mask, com.google.common.collect.LinkedHashMultimap$ValueEntry.matchesValue
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.hashTable, com.google.common.collect.LinkedHashMultimap$ValueEntry.nextInValueBucket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: com.google.common.collect.Hashing.smearedHash, com.google.common.collect.LinkedHashMultimap$ValueSet.mask, com.google.common.collect.LinkedHashMultimap$ValueEntry.matchesValue, com.google.common.collect.LinkedHashMultimap$ValueEntry.<init>, com.google.common.collect.LinkedHashMultimap.access$200 и другие...
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.hashTable, com.google.common.collect.LinkedHashMultimap$ValueEntry.nextInValueBucket, com.google.common.collect.LinkedHashMultimap$ValueSet.key, com.google.common.collect.LinkedHashMultimap$ValueSet.lastEntry, com.google.common.collect.LinkedHashMultimap$ValueSet.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void rehashIfNecessary() {
        // Байткод инструкций: 53
        // Вызовы методов: com.google.common.collect.Hashing.needsResizing, com.google.common.collect.LinkedHashMultimap$ValueSetLink.getSuccessorInValueSet и другие...
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.size, com.google.common.collect.LinkedHashMultimap$ValueSet.hashTable, com.google.common.collect.LinkedHashMultimap$ValueSet.firstEntry, com.google.common.collect.LinkedHashMultimap$ValueEntry.smearedValueHash, com.google.common.collect.LinkedHashMultimap$ValueEntry.nextInValueBucket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: com.google.common.collect.Hashing.smearedHash, com.google.common.collect.LinkedHashMultimap$ValueSet.mask, com.google.common.collect.LinkedHashMultimap$ValueEntry.matchesValue, com.google.common.collect.LinkedHashMultimap.access$500, com.google.common.collect.LinkedHashMultimap.access$600 и другие...
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.hashTable, com.google.common.collect.LinkedHashMultimap$ValueEntry.nextInValueBucket, com.google.common.collect.LinkedHashMultimap$ValueSet.size, com.google.common.collect.LinkedHashMultimap$ValueSet.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.Arrays.fill, com.google.common.collect.LinkedHashMultimap.access$600, com.google.common.collect.LinkedHashMultimap$ValueSetLink.getSuccessorInValueSet, com.google.common.collect.LinkedHashMultimap.access$200
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.hashTable, com.google.common.collect.LinkedHashMultimap$ValueSet.size, com.google.common.collect.LinkedHashMultimap$ValueSet.firstEntry, com.google.common.collect.LinkedHashMultimap$ValueSet.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.LinkedHashMultimap$ValueSetLink access$000(com.google.common.collect.LinkedHashMultimap$ValueSet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(com.google.common.collect.LinkedHashMultimap$ValueSet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$ValueSet.modCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
