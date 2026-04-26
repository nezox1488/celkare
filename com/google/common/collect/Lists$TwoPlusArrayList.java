package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Lists$TwoPlusArrayList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Lists$TwoPlusArrayList extends java.util.AbstractList implements java.io.Serializable, java.util.RandomAccess {

    // ========== ПОЛЯ ==========
    final java.lang.Object first;
    final java.lang.Object second;
    final java.lang.Object[] rest;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Lists$TwoPlusArrayList(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.AbstractList.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Lists$TwoPlusArrayList.first, com.google.common.collect.Lists$TwoPlusArrayList.second, com.google.common.collect.Lists$TwoPlusArrayList.rest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.math.IntMath.saturatedAdd
        // Доступ к полям: com.google.common.collect.Lists$TwoPlusArrayList.rest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.collect.Lists$TwoPlusArrayList.size, com.google.common.base.Preconditions.checkElementIndex
        // Доступ к полям: com.google.common.collect.Lists$TwoPlusArrayList.first, com.google.common.collect.Lists$TwoPlusArrayList.second, com.google.common.collect.Lists$TwoPlusArrayList.rest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
