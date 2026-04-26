package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Lists$TransformingSequentialList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Lists$TransformingSequentialList extends java.util.AbstractSequentialList implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final java.util.List fromList;
    final com.google.common.base.Function function;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Lists$TransformingSequentialList(java.util.List arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.AbstractSequentialList.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Lists$TransformingSequentialList.fromList, com.google.common.collect.Lists$TransformingSequentialList.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.clear
        // Доступ к полям: com.google.common.collect.Lists$TransformingSequentialList.fromList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: com.google.common.collect.Lists$TransformingSequentialList.fromList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.List.listIterator, com.google.common.collect.Lists$TransformingSequentialList$1.<init>
        // Доступ к полям: com.google.common.collect.Lists$TransformingSequentialList.fromList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.List.removeIf
        // Доступ к полям: com.google.common.collect.Lists$TransformingSequentialList.fromList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean lambda$removeIf$0(java.util.function.Predicate arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Function.apply, java.util.function.Predicate.test
        // Доступ к полям: com.google.common.collect.Lists$TransformingSequentialList.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
