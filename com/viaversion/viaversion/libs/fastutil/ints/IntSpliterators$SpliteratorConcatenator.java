package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntSpliterators$SpliteratorConcatenator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class IntSpliterators$SpliteratorConcatenator implements com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator {

    // ========== ПОЛЯ ==========
    private static final int EMPTY_CHARACTERISTICS = 16448;
    private static final int CHARACTERISTICS_NOT_SUPPORTED_WHILE_MULTIPLE = 5;
    final com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator[] instance7;
    int offset;
    int length;
    long remainingEstimatedExceptCurrent;
    int characteristics;

    // ========== МЕТОДЫ ==========

    public IntSpliterators$SpliteratorConcatenator(com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 26
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.recomputeRemaining, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.computeCharacteristics
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.remainingEstimatedExceptCurrent, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.characteristics, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long recomputeRemaining() {
        // Байткод инструкций: 50
        // Числовые константы: 9223372036854775807, 9223372036854775807, 9223372036854775807, 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.estimateSize
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int computeCharacteristics() {
        // Байткод инструкций: 38
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.characteristics
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void advanceNextSpliterator() {
        // Байткод инструкций: 26
        // Строковые константы: "advanceNextSpliterator() calle..."
        // Вызовы методов: java.lang.AssertionError.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.recomputeRemaining
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.remainingEstimatedExceptCurrent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.tryAdvance, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.advanceNextSpliterator
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.forEachRemaining, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.advanceNextSpliterator
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.forEachRemaining, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.advanceNextSpliterator
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long estimateSize() {
        // Байткод инструкций: 25
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.estimateSize
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.remainingEstimatedExceptCurrent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int characteristics() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntComparator getComparator() {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.getComparator, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.characteristics, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator trySplit() {
        // Байткод инструкций: 98
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.trySplit, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.characteristics, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.recomputeRemaining, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.computeCharacteristics, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.characteristics, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.remainingEstimatedExceptCurrent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long skip(long arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.skip, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.advanceNextSpliterator
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Spliterator$OfInt trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.tryAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Spliterator$OfPrimitive trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator getComparator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.getComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorConcatenator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
