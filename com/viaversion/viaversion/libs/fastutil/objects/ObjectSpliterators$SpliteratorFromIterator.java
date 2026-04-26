package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectSpliterators$SpliteratorFromIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectSpliterators$SpliteratorFromIterator implements com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator {

    // ========== ПОЛЯ ==========
    private static final int BATCH_INCREMENT_SIZE = 1024;
    private static final int BATCH_MAX_SIZE = 33554432;
    private final com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator iter;
    final int characteristics;
    private final boolean knownSize;
    private long size;
    private int nextBatchSize;
    private com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator delegate;

    // ========== МЕТОДЫ ==========

    ObjectSpliterators$SpliteratorFromIterator(com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator arg0, int arg1) {
        // Байткод инструкций: 23
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.nextBatchSize, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.delegate, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ObjectSpliterators$SpliteratorFromIterator(com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator arg0, long arg1, int arg2) {
        // Байткод инструкций: 38
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.nextBatchSize, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.delegate, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.knownSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.tryAdvance, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.hasNext, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.next, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.delegate, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.forEachRemaining, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.forEachRemaining
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.delegate, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long estimateSize() {
        // Байткод инструкций: 30
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.estimateSize, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.delegate, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.knownSize, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int characteristics() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator makeForSplit(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators.wrap
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator trySplit() {
        // Байткод инструкций: 119
        // Числовые константы: 33554432
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.hasNext, java.lang.Math.min, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.next, java.util.Arrays.copyOf, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.makeForSplit и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.knownSize, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.nextBatchSize, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long skip(long arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "Argument must be nonnegative: "
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectBigListIterator.skip и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.iter, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorFromIterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
