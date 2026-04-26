package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractRangeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractRangeSet implements com.google.common.collect.RangeSet {

    // ========== МЕТОДЫ ==========

    AbstractRangeSet() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(java.lang.Comparable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.rangeContaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract com.google.common.collect.Range rangeContaining(java.lang.Comparable arg0);

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.asRanges, java.util.Set.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void add(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Range.all, com.google.common.collect.AbstractRangeSet.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean enclosesAll(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.RangeSet.asRanges, com.google.common.collect.AbstractRangeSet.enclosesAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void addAll(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.RangeSet.asRanges, com.google.common.collect.AbstractRangeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeAll(com.google.common.collect.RangeSet arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.RangeSet.asRanges, com.google.common.collect.AbstractRangeSet.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean intersects(com.google.common.collect.Range arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.subRangeSet, com.google.common.collect.RangeSet.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean encloses(com.google.common.collect.Range arg0);

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.asRanges, com.google.common.collect.RangeSet.asRanges, java.util.Set.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.asRanges, java.util.Set.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.AbstractRangeSet.asRanges, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
