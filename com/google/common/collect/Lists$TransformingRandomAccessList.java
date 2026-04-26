package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Lists$TransformingRandomAccessList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Lists$TransformingRandomAccessList extends java.util.AbstractList implements java.util.RandomAccess, java.io.Serializable {

    // ========== ПОЛЯ ==========
    final java.util.List fromList;
    final com.google.common.base.Function function;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Lists$TransformingRandomAccessList(java.util.List arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.AbstractList.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Lists$TransformingRandomAccessList.fromList, com.google.common.collect.Lists$TransformingRandomAccessList.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.clear
        // Доступ к полям: com.google.common.collect.Lists$TransformingRandomAccessList.fromList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.List.get, com.google.common.base.Function.apply
        // Доступ к полям: com.google.common.collect.Lists$TransformingRandomAccessList.function, com.google.common.collect.Lists$TransformingRandomAccessList.fromList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Lists$TransformingRandomAccessList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.List.listIterator, com.google.common.collect.Lists$TransformingRandomAccessList$1.<init>
        // Доступ к полям: com.google.common.collect.Lists$TransformingRandomAccessList.fromList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.isEmpty
        // Доступ к полям: com.google.common.collect.Lists$TransformingRandomAccessList.fromList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.List.removeIf
        // Доступ к полям: com.google.common.collect.Lists$TransformingRandomAccessList.fromList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.List.remove, com.google.common.base.Function.apply
        // Доступ к полям: com.google.common.collect.Lists$TransformingRandomAccessList.function, com.google.common.collect.Lists$TransformingRandomAccessList.fromList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: com.google.common.collect.Lists$TransformingRandomAccessList.fromList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean lambda$removeIf$0(java.util.function.Predicate arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Function.apply, java.util.function.Predicate.test
        // Доступ к полям: com.google.common.collect.Lists$TransformingRandomAccessList.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
