package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntOpenHashSet$SetSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class IntOpenHashSet$SetSpliterator implements com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator {

    // ========== ПОЛЯ ==========
    private static final int POST_SPLIT_CHARACTERISTICS = 257;
    int pos;
    int max;
    int field10;
    boolean mustReturnNull;
    boolean hasSplit;
    final com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    IntOpenHashSet$SetSpliterator(com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.max, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    IntOpenHashSet$SetSpliterator(com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet arg0, int arg1, int arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.max, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.function.IntConsumer.accept и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.c, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: java.util.function.IntConsumer.accept и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int characteristics() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.hasSplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long estimateSize() {
        // Байткод инструкций: 48
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.access$100, java.lang.Math.min
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.hasSplit, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.c, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator trySplit() {
        // Байткод инструкций: 56
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.max, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.hasSplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long skip(long arg0) {
        // Байткод инструкций: 77
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator$OfInt trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.tryAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Spliterator$OfPrimitive trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet$SetSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
