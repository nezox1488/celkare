package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntSpliterators$ArraySpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class IntSpliterators$ArraySpliterator implements com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator {

    // ========== ПОЛЯ ==========
    private static final int BASE_CHARACTERISTICS = 16720;
    final int[] array;
    private final int offset;
    private int length;
    private int curr;
    final int characteristics;

    // ========== МЕТОДЫ ==========

    public IntSpliterators$ArraySpliterator(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.array, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.offset, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.array, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long estimateSize() {
        // Байткод инструкций: 7
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int characteristics() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator makeForSplit(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.array, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator trySplit() {
        // Байткод инструкций: 33
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.makeForSplit
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.length, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.array, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.SafeMath.safeLongToInt и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Spliterator$OfInt trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.tryAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Spliterator$OfPrimitive trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$ArraySpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
