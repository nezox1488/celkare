package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntSpliterators$SpliteratorFromIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class IntSpliterators$SpliteratorFromIterator implements com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator {

    // ========== ПОЛЯ ==========
    private static final int BATCH_INCREMENT_SIZE = 1024;
    private static final int BATCH_MAX_SIZE = 33554432;
    private final com.viaversion.viaversion.libs.fastutil.ints.IntIterator iter;
    final int characteristics;
    private final boolean knownSize;
    private long size;
    private int nextBatchSize;
    private com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator delegate;

    // ========== МЕТОДЫ ==========

    IntSpliterators$SpliteratorFromIterator(com.viaversion.viaversion.libs.fastutil.ints.IntIterator arg0, int arg1) {
        // Байткод инструкций: 23
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.size, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.nextBatchSize, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.delegate, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    IntSpliterators$SpliteratorFromIterator(com.viaversion.viaversion.libs.fastutil.ints.IntIterator arg0, long arg1, int arg2) {
        // Байткод инструкций: 38
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.size, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.nextBatchSize, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.delegate, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.knownSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.tryAdvance, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.hasNext, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.nextInt, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.delegate, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.forEachRemaining, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.forEachRemaining
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.delegate, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long estimateSize() {
        // Байткод инструкций: 30
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator.estimateSize, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.delegate, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.knownSize, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int characteristics() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator makeForSplit(int[] arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators.wrap
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator trySplit() {
        // Байткод инструкций: 119
        // Числовые константы: 33554432
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntIterator.hasNext, java.lang.Math.min, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.nextInt, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.makeForSplit и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.knownSize, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.size, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.nextBatchSize, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long skip(long arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "Argument must be nonnegative: "
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntBigListIterator.skip и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Spliterator$OfInt trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.tryAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Spliterator$OfPrimitive trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SpliteratorFromIterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
