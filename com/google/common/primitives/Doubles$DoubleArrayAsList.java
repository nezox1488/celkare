package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/Doubles$DoubleArrayAsList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Doubles$DoubleArrayAsList extends java.util.AbstractList implements java.util.RandomAccess, java.io.Serializable {

    // ========== ПОЛЯ ==========
    final double[] array;
    final int start;
    final int end;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Doubles$DoubleArrayAsList(double[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.primitives.Doubles$DoubleArrayAsList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Doubles$DoubleArrayAsList(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.AbstractList.<init>
        // Доступ к полям: com.google.common.primitives.Doubles$DoubleArrayAsList.array, com.google.common.primitives.Doubles$DoubleArrayAsList.start, com.google.common.primitives.Doubles$DoubleArrayAsList.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Доступ к полям: com.google.common.primitives.Doubles$DoubleArrayAsList.end, com.google.common.primitives.Doubles$DoubleArrayAsList.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Double get(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.primitives.Doubles$DoubleArrayAsList.size, com.google.common.base.Preconditions.checkElementIndex, java.lang.Double.valueOf
        // Доступ к полям: com.google.common.primitives.Doubles$DoubleArrayAsList.array, com.google.common.primitives.Doubles$DoubleArrayAsList.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Double.doubleValue, com.google.common.primitives.Doubles.access$000
        // Доступ к полям: com.google.common.primitives.Doubles$DoubleArrayAsList.array, com.google.common.primitives.Doubles$DoubleArrayAsList.start, com.google.common.primitives.Doubles$DoubleArrayAsList.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int indexOf(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Double.doubleValue, com.google.common.primitives.Doubles.access$000
        // Доступ к полям: com.google.common.primitives.Doubles$DoubleArrayAsList.array, com.google.common.primitives.Doubles$DoubleArrayAsList.start, com.google.common.primitives.Doubles$DoubleArrayAsList.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Double.doubleValue, com.google.common.primitives.Doubles.access$100
        // Доступ к полям: com.google.common.primitives.Doubles$DoubleArrayAsList.array, com.google.common.primitives.Doubles$DoubleArrayAsList.start, com.google.common.primitives.Doubles$DoubleArrayAsList.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Double set(int arg0, java.lang.Double arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.primitives.Doubles$DoubleArrayAsList.size, com.google.common.base.Preconditions.checkElementIndex, com.google.common.base.Preconditions.checkNotNull, java.lang.Double.doubleValue, java.lang.Double.valueOf
        // Доступ к полям: com.google.common.primitives.Doubles$DoubleArrayAsList.array, com.google.common.primitives.Doubles$DoubleArrayAsList.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.primitives.Doubles$DoubleArrayAsList.size, com.google.common.base.Preconditions.checkPositionIndexes, java.util.Collections.emptyList, com.google.common.primitives.Doubles$DoubleArrayAsList.<init>
        // Доступ к полям: com.google.common.primitives.Doubles$DoubleArrayAsList.array, com.google.common.primitives.Doubles$DoubleArrayAsList.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: com.google.common.primitives.Doubles$DoubleArrayAsList.size, java.util.AbstractList.equals и другие...
        // Доступ к полям: com.google.common.primitives.Doubles$DoubleArrayAsList.array, com.google.common.primitives.Doubles$DoubleArrayAsList.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.primitives.Doubles.hashCode
        // Доступ к полям: com.google.common.primitives.Doubles$DoubleArrayAsList.start, com.google.common.primitives.Doubles$DoubleArrayAsList.end, com.google.common.primitives.Doubles$DoubleArrayAsList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 45
        // Строковые константы: ", "
        // Вызовы методов: com.google.common.primitives.Doubles$DoubleArrayAsList.size, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.primitives.Doubles$DoubleArrayAsList.array, com.google.common.primitives.Doubles$DoubleArrayAsList.start, com.google.common.primitives.Doubles$DoubleArrayAsList.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    double[] toDoubleArray() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.copyOfRange
        // Доступ к полям: com.google.common.primitives.Doubles$DoubleArrayAsList.array, com.google.common.primitives.Doubles$DoubleArrayAsList.start, com.google.common.primitives.Doubles$DoubleArrayAsList.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object set(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.primitives.Doubles$DoubleArrayAsList.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.Doubles$DoubleArrayAsList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
