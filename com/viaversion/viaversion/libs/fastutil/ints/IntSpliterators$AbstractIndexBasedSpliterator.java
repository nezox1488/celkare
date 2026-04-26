package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntSpliterators$AbstractIndexBasedSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class IntSpliterators$AbstractIndexBasedSpliterator extends com.viaversion.viaversion.libs.fastutil.ints.AbstractIntSpliterator {

    // ========== ПОЛЯ ==========
    protected int pos;

    // ========== МЕТОДЫ ==========

    protected IntSpliterators$AbstractIndexBasedSpliterator(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractIntSpliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract int get(int arg0);

    protected abstract int getMaxPos();

    protected abstract com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator makeForSplit(int arg0, int arg1);

    protected int computeSplitPoint() {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.getMaxPos
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void splitPointCheck(int arg0, int arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "splitPoint ", " outside of range of current p...", " and range end "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int characteristics() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long estimateSize() {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.getMaxPos
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean tryAdvance(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.getMaxPos, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.get, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.getMaxPos, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.get, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.getMaxPos и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator trySplit() {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.getMaxPos, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.computeSplitPoint, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.splitPointCheck, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.makeForSplit
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator$OfInt trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.tryAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Spliterator$OfPrimitive trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
