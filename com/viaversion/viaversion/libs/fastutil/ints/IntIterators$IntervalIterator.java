package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntIterators$IntervalIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class IntIterators$IntervalIterator implements com.viaversion.viaversion.libs.fastutil.ints.IntListIterator {

    // ========== ПОЛЯ ==========
    private final int from;
    private final int field8;
    int curr;

    // ========== МЕТОДЫ ==========

    public IntIterators$IntervalIterator(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.from, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 11
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextInt() {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousInt() {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 6
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 8
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int skip(int arg0) {
        // Байткод инструкций: 43
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 28
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IntervalIterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
