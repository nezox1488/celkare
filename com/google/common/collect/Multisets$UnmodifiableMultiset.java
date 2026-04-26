package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Multisets$UnmodifiableMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Multisets$UnmodifiableMultiset extends com.google.common.collect.ForwardingMultiset implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.Multiset delegate;
    transient java.util.Set elementSet;
    transient java.util.Set entrySet;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Multisets$UnmodifiableMultiset(com.google.common.collect.Multiset arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingMultiset.<init>
        // Доступ к полям: com.google.common.collect.Multisets$UnmodifiableMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.google.common.collect.Multiset delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Multisets$UnmodifiableMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set createElementSet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Multiset.elementSet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.google.common.collect.Multisets$UnmodifiableMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set elementSet() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Multisets$UnmodifiableMultiset.createElementSet
        // Доступ к полям: com.google.common.collect.Multisets$UnmodifiableMultiset.elementSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.Multiset.entrySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.google.common.collect.Multisets$UnmodifiableMultiset.entrySet, com.google.common.collect.Multisets$UnmodifiableMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Multiset.iterator, com.google.common.collect.Iterators.unmodifiableIterator
        // Доступ к полям: com.google.common.collect.Multisets$UnmodifiableMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int add(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int setCount(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean setCount(java.lang.Object arg0, int arg1, int arg2) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multisets$UnmodifiableMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multisets$UnmodifiableMultiset.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
