package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntSpliterators$LateBindingSizeIndexBasedSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class IntSpliterators$LateBindingSizeIndexBasedSpliterator extends com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator {

    // ========== ПОЛЯ ==========
    protected int maxPos;
    private boolean maxPosFixed;

    // ========== МЕТОДЫ ==========

    protected IntSpliterators$LateBindingSizeIndexBasedSpliterator(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$LateBindingSizeIndexBasedSpliterator.maxPos, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$LateBindingSizeIndexBasedSpliterator.maxPosFixed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected IntSpliterators$LateBindingSizeIndexBasedSpliterator(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$LateBindingSizeIndexBasedSpliterator.maxPos, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$LateBindingSizeIndexBasedSpliterator.maxPosFixed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract int getMaxPosFromBackingStore();

    protected final int getMaxPos() {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$LateBindingSizeIndexBasedSpliterator.getMaxPosFromBackingStore
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$LateBindingSizeIndexBasedSpliterator.maxPosFixed, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$LateBindingSizeIndexBasedSpliterator.maxPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSpliterator trySplit() {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$AbstractIndexBasedSpliterator.trySplit, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$LateBindingSizeIndexBasedSpliterator.getMaxPosFromBackingStore
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$LateBindingSizeIndexBasedSpliterator.maxPosFixed, com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$LateBindingSizeIndexBasedSpliterator.maxPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator$OfInt trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$LateBindingSizeIndexBasedSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator$OfPrimitive trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$LateBindingSizeIndexBasedSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSpliterators$LateBindingSizeIndexBasedSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
