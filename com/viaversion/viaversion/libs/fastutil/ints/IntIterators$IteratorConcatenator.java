package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntIterators$IteratorConcatenator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class IntIterators$IteratorConcatenator implements com.viaversion.viaversion.libs.fastutil.ints.IntIterator {

    // ========== ПОЛЯ ==========
    final com.viaversion.viaversion.libs.fastutil.ints.IntIterator[] instance7;
    int offset;
    int length;
    int lastOffset;

    // ========== МЕТОДЫ ==========

    public IntIterators$IteratorConcatenator(com.viaversion.viaversion.libs.fastutil.ints.IntIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.advance
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.lastOffset, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextInt() {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.hasNext, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.nextInt, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.advance
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterator.forEachRemaining, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.advance
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterator.forEachRemaining, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.advance
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.remove
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.lastOffset, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 64
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.skip и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.lastOffset, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterators$IteratorConcatenator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
