package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AtomicDoubleArray.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class AtomicDoubleArray implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private transient java.util.concurrent.atomic.AtomicLongArray longs;

    // ========== МЕТОДЫ ==========

    public AtomicDoubleArray(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicLongArray.<init>
        // Доступ к полям: com.google.common.util.concurrent.AtomicDoubleArray.longs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AtomicDoubleArray(double[] arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Object.<init>, java.lang.Double.doubleToRawLongBits, java.util.concurrent.atomic.AtomicLongArray.<init>
        // Доступ к полям: com.google.common.util.concurrent.AtomicDoubleArray.longs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int length() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLongArray.length
        // Доступ к полям: com.google.common.util.concurrent.AtomicDoubleArray.longs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final double get(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicLongArray.get, java.lang.Double.longBitsToDouble
        // Доступ к полям: com.google.common.util.concurrent.AtomicDoubleArray.longs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final void set(int arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, java.util.concurrent.atomic.AtomicLongArray.set
        // Доступ к полям: com.google.common.util.concurrent.AtomicDoubleArray.longs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void lazySet(int arg0, double arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.AtomicDoubleArray.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getAndSet(int arg0, double arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, java.util.concurrent.atomic.AtomicLongArray.getAndSet, java.lang.Double.longBitsToDouble
        // Доступ к полям: com.google.common.util.concurrent.AtomicDoubleArray.longs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final boolean compareAndSet(int arg0, double arg1, double arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, java.util.concurrent.atomic.AtomicLongArray.compareAndSet
        // Доступ к полям: com.google.common.util.concurrent.AtomicDoubleArray.longs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean weakCompareAndSet(int arg0, double arg1, double arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, java.util.concurrent.atomic.AtomicLongArray.weakCompareAndSet
        // Доступ к полям: com.google.common.util.concurrent.AtomicDoubleArray.longs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final double getAndAdd(int arg0, double arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.concurrent.atomic.AtomicLongArray.get, java.lang.Double.longBitsToDouble, java.lang.Double.doubleToRawLongBits, java.util.concurrent.atomic.AtomicLongArray.compareAndSet
        // Доступ к полям: com.google.common.util.concurrent.AtomicDoubleArray.longs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double addAndGet(int arg0, double arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.concurrent.atomic.AtomicLongArray.get, java.lang.Double.longBitsToDouble, java.lang.Double.doubleToRawLongBits, java.util.concurrent.atomic.AtomicLongArray.compareAndSet
        // Доступ к полям: com.google.common.util.concurrent.AtomicDoubleArray.longs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 52
        // Строковые константы: "[]"
        // Вызовы методов: com.google.common.util.concurrent.AtomicDoubleArray.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.concurrent.atomic.AtomicLongArray.get, java.lang.Double.longBitsToDouble и другие...
        // Доступ к полям: com.google.common.util.concurrent.AtomicDoubleArray.longs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, com.google.common.util.concurrent.AtomicDoubleArray.length, java.io.ObjectOutputStream.writeInt, com.google.common.util.concurrent.AtomicDoubleArray.get, java.io.ObjectOutputStream.writeDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, java.util.concurrent.atomic.AtomicLongArray.<init>, java.io.ObjectInputStream.readDouble, com.google.common.util.concurrent.AtomicDoubleArray.set
        // Доступ к полям: com.google.common.util.concurrent.AtomicDoubleArray.longs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
