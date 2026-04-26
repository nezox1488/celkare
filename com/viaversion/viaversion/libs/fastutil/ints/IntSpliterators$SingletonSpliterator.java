package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntSpliterators$SingletonSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class IntSpliterators$SingletonSpliterator implements com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator {

    // ========== ПОЛЯ ==========
    private final int element;
    private final com.viaversion.viaversion.libs.fastutil.ints.IntComparator comparator;
    private boolean consumed;
    private static final int CHARACTERISTICS = 17749;

    // ========== МЕТОДЫ ==========

    public IntSpliterators$SingletonSpliterator(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntSpliterators$SingletonSpliterator(int arg0, com.viaversion.viaversion.libs.fastutil.ints.IntComparator arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.consumed, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.element, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.consumed, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator trySplit() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long estimateSize() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.consumed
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

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.consumed, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntComparator getComparator() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long skip(long arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Spliterator$OfInt trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.tryAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Spliterator$OfPrimitive trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator getComparator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.getComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$SingletonSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
