package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntSpliterators$IntervalSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class IntSpliterators$IntervalSpliterator implements com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator {

    // ========== ПОЛЯ ==========
    private static final int DONT_SPLIT_THRESHOLD = 2;
    private static final int CHARACTERISTICS = 17749;
    private int curr;
    private int field8;

    // ========== МЕТОДЫ ==========

    public IntSpliterators$IntervalSpliterator(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long estimateSize() {
        // Байткод инструкций: 8
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.to, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int characteristics() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntComparator getComparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator trySplit() {
        // Байткод инструкций: 39
        // Числовые константы: 2
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.to, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long skip(long arg0) {
        // Байткод инструкций: 63
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.SafeMath.safeLongToInt и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Spliterator$OfInt trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.tryAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Spliterator$OfPrimitive trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator getComparator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.getComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$IntervalSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
