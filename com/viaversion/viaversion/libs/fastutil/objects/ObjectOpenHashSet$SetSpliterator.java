package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectOpenHashSet$SetSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ObjectOpenHashSet$SetSpliterator implements com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator {

    // ========== ПОЛЯ ==========
    private static final int POST_SPLIT_CHARACTERISTICS = 1;
    int pos;
    int max;
    int field10;
    boolean mustReturnNull;
    boolean hasSplit;
    final com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    ObjectOpenHashSet$SetSpliterator(com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.max, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ObjectOpenHashSet$SetSpliterator(com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet arg0, int arg1, int arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.max, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryAdvance(java.util.function.Consumer arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.function.Consumer.accept и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.c, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: java.util.function.Consumer.accept и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int characteristics() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.hasSplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long estimateSize() {
        // Байткод инструкций: 48
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.access$100, java.lang.Math.min
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.hasSplit, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.size, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.c, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator trySplit() {
        // Байткод инструкций: 56
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.max, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.hasSplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long skip(long arg0) {
        // Байткод инструкций: 77
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSpliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator trySplit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectOpenHashSet$SetSpliterator.trySplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
