package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectSpliterators$SpliteratorConcatenator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectSpliterators$SpliteratorConcatenator implements com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator {

    // ========== ПОЛЯ ==========
    private static final int EMPTY_CHARACTERISTICS = 16448;
    private static final int CHARACTERISTICS_NOT_SUPPORTED_WHILE_MULTIPLE = 5;
    final com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator[] instance7;
    int offset;
    int length;
    long remainingEstimatedExceptCurrent;
    int characteristics;

    // ========== МЕТОДЫ ==========

    public ObjectSpliterators$SpliteratorConcatenator(com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 26
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.recomputeRemaining, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.computeCharacteristics
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.remainingEstimatedExceptCurrent, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.characteristics, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long recomputeRemaining() {
        // Байткод инструкций: 50
        // Числовые константы: 9223372036854775807, 9223372036854775807, 9223372036854775807, 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.estimateSize
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int computeCharacteristics() {
        // Байткод инструкций: 38
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.characteristics
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void advanceNextSpliterator() {
        // Байткод инструкций: 26
        // Строковые константы: "advanceNextSpliterator() calle..."
        // Вызовы методов: java.lang.AssertionError.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.recomputeRemaining
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.remainingEstimatedExceptCurrent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.tryAdvance, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.advanceNextSpliterator
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.forEachRemaining, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.advanceNextSpliterator
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long estimateSize() {
        // Байткод инструкций: 25
        // Числовые константы: 9223372036854775807
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.estimateSize
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.remainingEstimatedExceptCurrent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int characteristics() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Comparator getComparator() {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.getComparator, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.characteristics, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator trySplit() {
        // Байткод инструкций: 98
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.trySplit, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.characteristics, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.recomputeRemaining, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.computeCharacteristics, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.offset, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.characteristics, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.remainingEstimatedExceptCurrent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long skip(long arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator.skip, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.advanceNextSpliterator
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.a, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$SpliteratorConcatenator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
