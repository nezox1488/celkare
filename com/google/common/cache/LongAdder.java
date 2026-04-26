package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LongAdder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LongAdder extends com.google.common.cache.Striped64 implements java.io.Serializable, com.google.common.cache.LongAddable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 7249069246863182397;

    // ========== МЕТОДЫ ==========

    final long method8(long arg0, long arg1) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public LongAdder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.Striped64.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(long arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.google.common.cache.LongAdder.casBase, java.lang.ThreadLocal.get, com.google.common.cache.Striped64$Cell.cas, com.google.common.cache.LongAdder.retryUpdate и другие...
        // Доступ к полям: com.google.common.cache.LongAdder.cells, com.google.common.cache.LongAdder.base, com.google.common.cache.LongAdder.threadHashCode, com.google.common.cache.Striped64$Cell.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void increment() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LongAdder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void decrement() {
        // Байткод инструкций: 4
        // Числовые константы: -1
        // Вызовы методов: com.google.common.cache.LongAdder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long sum() {
        // Байткод инструкций: 34
        // Доступ к полям: com.google.common.cache.LongAdder.base, com.google.common.cache.LongAdder.cells, com.google.common.cache.Striped64$Cell.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void reset() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LongAdder.internalReset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long sumThenReset() {
        // Байткод инструкций: 40
        // Доступ к полям: com.google.common.cache.LongAdder.base, com.google.common.cache.LongAdder.cells, com.google.common.cache.Striped64$Cell.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LongAdder.sum, java.lang.Long.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long longValue() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.cache.LongAdder.sum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int intValue() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LongAdder.sum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float floatValue() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LongAdder.sum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double doubleValue() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.LongAdder.sum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, com.google.common.cache.LongAdder.sum, java.io.ObjectOutputStream.writeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readLong
        // Доступ к полям: com.google.common.cache.LongAdder.busy, com.google.common.cache.LongAdder.cells, com.google.common.cache.LongAdder.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
