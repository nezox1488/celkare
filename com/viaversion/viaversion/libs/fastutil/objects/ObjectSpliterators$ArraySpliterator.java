package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectSpliterators$ArraySpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectSpliterators$ArraySpliterator implements com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator {

    // ========== ПОЛЯ ==========
    private static final int BASE_CHARACTERISTICS = 16464;
    final java.lang.Object[] array;
    private final int offset;
    private int length;
    private int curr;
    final int characteristics;

    // ========== МЕТОДЫ ==========

    public ObjectSpliterators$ArraySpliterator(java.lang.Object[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.array, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.offset, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.curr, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.array, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long estimateSize() {
        // Байткод инструкций: 7
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int characteristics() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator makeForSplit(int arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.array, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.characteristics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator trySplit() {
        // Байткод инструкций: 33
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.makeForSplit
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.curr, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.curr, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.length, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.array, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.SafeMath.safeLongToInt и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.curr, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$ArraySpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
