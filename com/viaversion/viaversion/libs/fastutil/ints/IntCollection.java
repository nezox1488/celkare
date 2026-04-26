package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface IntCollection implements java.util.Collection, com.viaversion.viaversion.libs.fastutil.ints.IntIterable {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.libs.fastutil.ints.IntIterator iterator();

    public com.viaversion.viaversion.libs.fastutil.ints.IntIterator intIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator spliterator() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.iterator, com.viaversion.viaversion.libs.fastutil.Size64.sizeOf, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators.asSpliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator intSpliterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean add(int arg0);

    public abstract boolean contains(int arg0);

    public abstract boolean rem(int arg0);

    public boolean add(java.lang.Integer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.intValue, com.viaversion.viaversion.libs.fastutil.ints.IntCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Integer.intValue, com.viaversion.viaversion.libs.fastutil.ints.IntCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Integer.intValue, com.viaversion.viaversion.libs.fastutil.ints.IntCollection.rem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract int[] toIntArray();

    public int[] toIntArray(int[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract int[] toArray(int[] arg0);

    public abstract boolean addAll(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0);

    public abstract boolean containsAll(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0);

    public abstract boolean removeAll(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0);

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeIf(java.util.function.IntPredicate arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.IntCollection.iterator, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.hasNext, com.viaversion.viaversion.libs.fastutil.ints.IntIterator.nextInt, java.util.function.IntPredicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeIf(com.viaversion.viaversion.libs.fastutil.ints.IntPredicate arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean retainAll(com.viaversion.viaversion.libs.fastutil.ints.IntCollection arg0);

    public java.util.stream.Stream stream() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.Collection.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.IntStream intStream() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.intSpliterator, java.util.stream.StreamSupport.intStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream parallelStream() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.Collection.parallelStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.IntStream intParallelStream() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.intSpliterator, java.util.stream.StreamSupport.intStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntCollection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$removeIf$0(java.util.function.Predicate arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.valueOf, java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
