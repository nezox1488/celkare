package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntIterators$AbstractIndexBasedIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class IntIterators$AbstractIndexBasedIterator extends com.viaversion.viaversion.libs.fastutil.ints.AbstractIntIterator {

    // ========== ПОЛЯ ==========
    protected final int minPos;
    protected int pos;
    protected int lastReturned;

    // ========== МЕТОДЫ ==========

    protected IntIterators$AbstractIndexBasedIterator(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntIterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.minPos, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract int get(int arg0);

    protected abstract void remove(int arg0);

    protected abstract int getMaxPos();

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.getMaxPos
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextInt() {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.hasNext, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.get
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.remove
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.lastReturned, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.getMaxPos, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.get, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.getMaxPos
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
