package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Multiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Multiset implements java.util.Collection {

    // ========== МЕТОДЫ ==========

    public abstract int size();

    public abstract int count(java.lang.Object arg0);

    public abstract int add(java.lang.Object arg0, int arg1);

    public abstract int remove(java.lang.Object arg0, int arg1);

    public abstract int setCount(java.lang.Object arg0, int arg1);

    public abstract boolean setCount(java.lang.Object arg0, int arg1, int arg2);

    public abstract java.util.Set elementSet();

    public abstract java.util.Set entrySet();

    public void forEachEntry(java.util.function.ObjIntConsumer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multiset.entrySet, java.util.Set.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean equals(java.lang.Object arg0);

    public abstract int hashCode();

    public abstract java.lang.String toString();

    public abstract java.util.Iterator iterator();

    public abstract boolean contains(java.lang.Object arg0);

    public abstract boolean containsAll(java.util.Collection arg0);

    public abstract boolean add(java.lang.Object arg0);

    public abstract boolean remove(java.lang.Object arg0);

    public abstract boolean removeAll(java.util.Collection arg0);

    public abstract boolean retainAll(java.util.Collection arg0);

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Multiset.entrySet, java.util.Set.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multisets.spliteratorImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$forEach$1(java.util.function.Consumer arg0, com.google.common.collect.Multiset$Entry arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.Multiset$Entry.getElement, com.google.common.collect.Multiset$Entry.getCount, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$forEachEntry$0(java.util.function.ObjIntConsumer arg0, com.google.common.collect.Multiset$Entry arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.Multiset$Entry.getElement, com.google.common.collect.Multiset$Entry.getCount, java.util.function.ObjIntConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
