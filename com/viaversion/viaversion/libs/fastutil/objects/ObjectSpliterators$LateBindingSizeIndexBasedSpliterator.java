package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectSpliterators$LateBindingSizeIndexBasedSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ObjectSpliterators$LateBindingSizeIndexBasedSpliterator extends com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator {

    // ========== ПОЛЯ ==========
    protected int maxPos;
    private boolean maxPosFixed;

    // ========== МЕТОДЫ ==========

    protected ObjectSpliterators$LateBindingSizeIndexBasedSpliterator(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$LateBindingSizeIndexBasedSpliterator.maxPos, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$LateBindingSizeIndexBasedSpliterator.maxPosFixed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ObjectSpliterators$LateBindingSizeIndexBasedSpliterator(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$LateBindingSizeIndexBasedSpliterator.maxPos, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$LateBindingSizeIndexBasedSpliterator.maxPosFixed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract int getMaxPosFromBackingStore();

    protected final int getMaxPos() {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$LateBindingSizeIndexBasedSpliterator.getMaxPosFromBackingStore
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$LateBindingSizeIndexBasedSpliterator.maxPosFixed, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$LateBindingSizeIndexBasedSpliterator.maxPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator trySplit() {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$AbstractIndexBasedSpliterator.trySplit, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$LateBindingSizeIndexBasedSpliterator.getMaxPosFromBackingStore
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$LateBindingSizeIndexBasedSpliterator.maxPosFixed, com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$LateBindingSizeIndexBasedSpliterator.maxPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterators$LateBindingSizeIndexBasedSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
