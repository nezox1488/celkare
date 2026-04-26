package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingList extends com.google.common.collect.ForwardingCollection implements java.util.List {

    // ========== МЕТОДЫ ==========

    protected ForwardingList() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.List delegate();

    public void add(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(int arg0, java.util.Collection arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate, java.util.List.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int indexOf(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate, java.util.List.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate, java.util.List.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.ListIterator listIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate, java.util.List.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate, java.util.List.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate, java.util.List.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object set(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate, java.util.List.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate, java.util.List.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate, java.util.List.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate, java.util.List.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean standardAdd(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ForwardingList.size, com.google.common.collect.ForwardingList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardAddAll(int arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Lists.addAllImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int standardIndexOf(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Lists.indexOfImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int standardLastIndexOf(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Lists.lastIndexOfImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.util.Iterator standardIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.ListIterator standardListIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.ListIterator standardListIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Lists.listIteratorImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List standardSubList(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Lists.subListImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean standardEquals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Lists.equalsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int standardHashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Lists.hashCodeImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingList.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
