package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/RangeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface RangeSet {

    // ========== МЕТОДЫ ==========

    public abstract boolean contains(java.lang.Comparable arg0);

    public abstract com.google.common.collect.Range rangeContaining(java.lang.Comparable arg0);

    public abstract boolean intersects(com.google.common.collect.Range arg0);

    public abstract boolean encloses(com.google.common.collect.Range arg0);

    public abstract boolean enclosesAll(com.google.common.collect.RangeSet arg0);

    public boolean enclosesAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.RangeSet.encloses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean isEmpty();

    public abstract com.google.common.collect.Range span();

    public abstract java.util.Set asRanges();

    public abstract java.util.Set asDescendingSetOfRanges();

    public abstract com.google.common.collect.RangeSet complement();

    public abstract com.google.common.collect.RangeSet subRangeSet(com.google.common.collect.Range arg0);

    public abstract void add(com.google.common.collect.Range arg0);

    public abstract void remove(com.google.common.collect.Range arg0);

    public abstract void clear();

    public abstract void addAll(com.google.common.collect.RangeSet arg0);

    public void addAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.RangeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void removeAll(com.google.common.collect.RangeSet arg0);

    public void removeAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.RangeSet.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean equals(java.lang.Object arg0);

    public abstract int hashCode();

    public abstract java.lang.String toString();

}
