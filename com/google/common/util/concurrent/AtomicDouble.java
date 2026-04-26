package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AtomicDouble.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class AtomicDouble extends java.lang.Number implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private volatile transient long value;
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater updater;

    // ========== МЕТОДЫ ==========

    public AtomicDouble(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Number.<init>, java.lang.Double.doubleToRawLongBits
        // Доступ к полям: com.google.common.util.concurrent.AtomicDouble.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AtomicDouble() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Number.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double get() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Double.longBitsToDouble
        // Доступ к полям: com.google.common.util.concurrent.AtomicDouble.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final void set(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Double.doubleToRawLongBits
        // Доступ к полям: com.google.common.util.concurrent.AtomicDouble.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void lazySet(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AtomicDouble.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getAndSet(double arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, java.util.concurrent.atomic.AtomicLongFieldUpdater.getAndSet, java.lang.Double.longBitsToDouble
        // Доступ к полям: com.google.common.util.concurrent.AtomicDouble.updater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final boolean compareAndSet(double arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, java.util.concurrent.atomic.AtomicLongFieldUpdater.compareAndSet
        // Доступ к полям: com.google.common.util.concurrent.AtomicDouble.updater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean weakCompareAndSet(double arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, java.util.concurrent.atomic.AtomicLongFieldUpdater.weakCompareAndSet
        // Доступ к полям: com.google.common.util.concurrent.AtomicDouble.updater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final double getAndAdd(double arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Double.longBitsToDouble, java.lang.Double.doubleToRawLongBits, java.util.concurrent.atomic.AtomicLongFieldUpdater.compareAndSet
        // Доступ к полям: com.google.common.util.concurrent.AtomicDouble.value, com.google.common.util.concurrent.AtomicDouble.updater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double addAndGet(double arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Double.longBitsToDouble, java.lang.Double.doubleToRawLongBits, java.util.concurrent.atomic.AtomicLongFieldUpdater.compareAndSet
        // Доступ к полям: com.google.common.util.concurrent.AtomicDouble.value, com.google.common.util.concurrent.AtomicDouble.updater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AtomicDouble.get, java.lang.Double.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int intValue() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AtomicDouble.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long longValue() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AtomicDouble.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float floatValue() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AtomicDouble.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double doubleValue() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AtomicDouble.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, com.google.common.util.concurrent.AtomicDouble.get, java.io.ObjectOutputStream.writeDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readDouble, com.google.common.util.concurrent.AtomicDouble.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
