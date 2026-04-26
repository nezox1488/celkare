package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingCollection extends com.google.common.collect.ForwardingObject implements java.util.Collection {

    // ========== МЕТОДЫ ==========

    protected ForwardingCollection() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingObject.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.Collection delegate();

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate, java.util.Collection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate, java.util.Collection.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate, java.util.Collection.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate, java.util.Collection.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate, java.util.Collection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate, java.util.Collection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate, java.util.Collection.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate, java.util.Collection.containsAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate, java.util.Collection.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate, java.util.Collection.retainAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate, java.util.Collection.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object[] toArray() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate, java.util.Collection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] toArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate, java.util.Collection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean standardContains(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingCollection.iterator, com.google.common.collect.Iterators.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardContainsAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Collections2.containsAllImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardAddAll(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Collection.iterator, com.google.common.collect.Iterators.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardRemove(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.ForwardingCollection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Objects.equal, java.util.Iterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardRemoveAll(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingCollection.iterator, com.google.common.collect.Iterators.removeAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardRetainAll(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingCollection.iterator, com.google.common.collect.Iterators.retainAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void standardClear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingCollection.iterator, com.google.common.collect.Iterators.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean standardIsEmpty() {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.collect.ForwardingCollection.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.String standardToString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Collections2.toStringImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object[] standardToArray() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ForwardingCollection.size, com.google.common.collect.ForwardingCollection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object[] standardToArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ObjectArrays.toArrayImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingCollection.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
