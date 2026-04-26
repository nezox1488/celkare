package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/Object2ObjectOpenHashMap$MapSpliterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Object2ObjectOpenHashMap$MapSpliterator {

    // ========== ПОЛЯ ==========
    int pos;
    int max;
    int field10;
    boolean mustReturnNull;
    boolean hasSplit;
    final com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    Object2ObjectOpenHashMap$MapSpliterator(com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.max, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Object2ObjectOpenHashMap$MapSpliterator(com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap arg0, int arg1, int arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.max, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void acceptOnIndex(java.lang.Object arg0, int arg1);

    abstract com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator makeForSplit(int arg0, int arg1, boolean arg2);

    public boolean tryAdvance(java.lang.Object arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.acceptOnIndex и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.c, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.acceptOnIndex и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.c, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long estimateSize() {
        // Байткод инструкций: 48
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.access$100, java.lang.Math.min
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.hasSplit, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.c, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator trySplit() {
        // Байткод инструкций: 52
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.makeForSplit и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.max, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.hasSplit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long skip(long arg0) {
        // Байткод инструкций: 77
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.mustReturnNull, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.pos, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapSpliterator.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
