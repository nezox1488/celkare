package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntIterators$AbstractIndexBasedListIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class IntIterators$AbstractIndexBasedListIterator extends com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator implements com.viaversion.viaversion.libs.fastutil.ints.IntListIterator {

    // ========== МЕТОДЫ ==========

    protected IntIterators$AbstractIndexBasedListIterator(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void add(int arg0, int arg1);

    protected abstract void set(int arg0, int arg1);

    public boolean hasPrevious() {
        // Байткод инструкций: 11
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.minPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int previousInt() {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.hasPrevious, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.get
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void add(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.add
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.set
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int back(int arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.minPos, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$AbstractIndexBasedListIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
