package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Lists$OnePlusArrayList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Lists$OnePlusArrayList extends java.util.AbstractList implements java.io.Serializable, java.util.RandomAccess {

    // ========== ПОЛЯ ==========
    final java.lang.Object first;
    final java.lang.Object[] rest;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Lists$OnePlusArrayList(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.AbstractList.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Lists$OnePlusArrayList.first, com.google.common.collect.Lists$OnePlusArrayList.rest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.math.IntMath.saturatedAdd
        // Доступ к полям: com.google.common.collect.Lists$OnePlusArrayList.rest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.Lists$OnePlusArrayList.size, com.google.common.base.Preconditions.checkElementIndex
        // Доступ к полям: com.google.common.collect.Lists$OnePlusArrayList.first, com.google.common.collect.Lists$OnePlusArrayList.rest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
