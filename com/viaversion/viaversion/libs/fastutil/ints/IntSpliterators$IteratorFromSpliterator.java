package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntSpliterators$IteratorFromSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class IntSpliterators$IteratorFromSpliterator implements com.viaversion.viaversion.libs.fastutil.ints.IntIterator, com.viaversion.viaversion.libs.fastutil.ints.IntConsumer {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator spliterator;
    private int holder;
    private boolean hasPeeked;

    // ========== МЕТОДЫ ==========

    IntSpliterators$IteratorFromSpliterator(com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.holder, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.hasPeeked, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void accept(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.holder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.tryAdvance
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.hasPeeked, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextInt() {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.tryAdvance, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.hasPeeked, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.holder, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.function.IntConsumer.accept, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.forEachRemaining
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.hasPeeked, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.holder, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.skip
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.hasPeeked, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IteratorFromSpliterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
