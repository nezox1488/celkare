package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ObjectArrays.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ObjectArrays {

    // ========== ПОЛЯ ==========
    static final java.lang.Object[] EMPTY_ARRAY;

    // ========== МЕТОДЫ ==========

    private ObjectArrays() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object[] newArray(java.lang.Class arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.reflect.Array.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] newArray(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Platform.newArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] concat(java.lang.Object[] arg0, java.lang.Object[] arg1, java.lang.Class arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.collect.ObjectArrays.newArray, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] concat(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.ObjectArrays.newArray, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object[] concat(java.lang.Object[] arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Arrays.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] toArrayImpl(java.util.Collection arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.Collection.size, com.google.common.collect.ObjectArrays.newArray, com.google.common.collect.ObjectArrays.fillArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] toArrayImpl(java.lang.Object[] arg0, int arg1, int arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndexes, com.google.common.collect.ObjectArrays.newArray, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] toArrayImpl(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collection.size, com.google.common.collect.ObjectArrays.fillArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] copyAsObjectArray(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndexes, java.lang.System.arraycopy
        // Доступ к полям: com.google.common.collect.ObjectArrays.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object[] fillArray(java.lang.Iterable arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void swap(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Object[] checkElementsNotNull(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ObjectArrays.checkElementsNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] checkElementsNotNull(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.ObjectArrays.checkElementNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object checkElementNotNull(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "at index "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.NullPointerException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
