package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntArrayList$Spliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class IntArrayList$Spliterator implements com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator {

    // ========== ПОЛЯ ==========
    boolean hasSplit;
    int pos;
    int max;
    static final boolean $assertionsDisabled;
    final com.viaversion.viaversion.libs.fastutil.ints.IntArrayList this$0;

    // ========== МЕТОДЫ ==========

    public IntArrayList$Spliterator(com.viaversion.viaversion.libs.fastutil.ints.IntArrayList arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private IntArrayList$Spliterator(com.viaversion.viaversion.libs.fastutil.ints.IntArrayList arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 40
        // Строковые константы: "pos ", " must be <= max "
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.hasSplit, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.$assertionsDisabled, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getWorkingMax() {
        // Байткод инструкций: 12
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.hasSplit, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.max, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int characteristics() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long estimateSize() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.getWorkingMax
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean tryAdvance(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.getWorkingMax, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.getWorkingMax, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.getWorkingMax и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator trySplit() {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.getWorkingMax, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.pos, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.max, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.hasSplit, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator$OfInt trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.tryAdvance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Spliterator$OfPrimitive trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayList$Spliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
