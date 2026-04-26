package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/CartesianList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CartesianList extends java.util.AbstractList implements java.util.RandomAccess {

    // ========== ПОЛЯ ==========
    private final transient com.google.common.collect.ImmutableList axes;
    private final transient int[] axesSizeProduct;

    // ========== МЕТОДЫ ==========

    static java.util.List create(java.util.List arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.List.size, com.google.common.collect.ImmutableList$Builder.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    CartesianList(com.google.common.collect.ImmutableList arg0) {
        // Байткод инструкций: 55
        // Строковые константы: "Cartesian product too large; m..."
        // Вызовы методов: java.util.AbstractList.<init>, com.google.common.collect.ImmutableList.size, com.google.common.collect.ImmutableList.get, java.util.List.size, com.google.common.math.IntMath.checkedMultiply и другие...
        // Доступ к полям: com.google.common.collect.CartesianList.axes, com.google.common.collect.CartesianList.axesSizeProduct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getAxisIndexForProductIndex(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.ImmutableList.get, java.util.List.size
        // Доступ к полям: com.google.common.collect.CartesianList.axesSizeProduct, com.google.common.collect.CartesianList.axes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.ImmutableList get(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.CartesianList.size, com.google.common.base.Preconditions.checkElementIndex, com.google.common.collect.CartesianList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.collect.CartesianList.axesSizeProduct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.List.size, com.google.common.collect.ImmutableList.size, java.util.List.listIterator, java.util.ListIterator.hasNext, java.util.ListIterator.nextIndex
        // Доступ к полям: com.google.common.collect.CartesianList.axes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.CartesianList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableList access$000(com.google.common.collect.CartesianList arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.CartesianList.axes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(com.google.common.collect.CartesianList arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.CartesianList.getAxisIndexForProductIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
