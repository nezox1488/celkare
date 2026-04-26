package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntImmutableList$Spliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class IntImmutableList$Spliterator implements com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator {

    // ========== ПОЛЯ ==========
    int pos;
    int max;
    static final boolean $assertionsDisabled;
    final com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList this$0;

    // ========== МЕТОДЫ ==========

    public IntImmutableList$Spliterator(com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.access$000, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private IntImmutableList$Spliterator(com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "pos ", " must be <= max "
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.$assertionsDisabled, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int characteristics() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long estimateSize() {
        // Байткод инструкций: 7
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.max, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean tryAdvance(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.access$000, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.max, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.access$000, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.max, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.SafeMath.safeLongToInt и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator trySplit() {
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.max, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator$OfInt trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.tryAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Spliterator$OfPrimitive trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$Spliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
