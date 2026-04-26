package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingMultiset extends com.google.common.collect.ForwardingCollection implements com.google.common.collect.Multiset {

    // ========== МЕТОДЫ ==========

    protected ForwardingMultiset() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract com.google.common.collect.Multiset delegate();

    public int count(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.delegate, com.google.common.collect.Multiset.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int add(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.delegate, com.google.common.collect.Multiset.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.delegate, com.google.common.collect.Multiset.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Set elementSet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.delegate, com.google.common.collect.Multiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.delegate, com.google.common.collect.Multiset.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.delegate, com.google.common.collect.Multiset.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.delegate, com.google.common.collect.Multiset.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setCount(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.delegate, com.google.common.collect.Multiset.setCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean setCount(java.lang.Object arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.delegate, com.google.common.collect.Multiset.setCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardContains(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void standardClear() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.entrySet, java.util.Set.iterator, com.google.common.collect.Iterators.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int standardCount(java.lang.Object arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Multiset$Entry.getElement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean standardAdd(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardAddAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multisets.addAllImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardRemove(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardRemoveAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multisets.removeAllImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardRetainAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multisets.retainAllImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int standardSetCount(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Multisets.setCountImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean standardSetCount(java.lang.Object arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Multisets.setCountImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.util.Iterator standardIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multisets.iteratorImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int standardSize() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multisets.sizeImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean standardEquals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Multisets.equalsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int standardHashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.entrySet, java.util.Set.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.String standardToString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.entrySet, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
