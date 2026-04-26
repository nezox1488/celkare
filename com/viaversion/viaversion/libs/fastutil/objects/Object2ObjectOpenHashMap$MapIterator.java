package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/Object2ObjectOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Object2ObjectOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList wrapped;
    final com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Object2ObjectOpenHashMap$MapIterator(com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.pos, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.last, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void acceptOnIndex(java.lang.Object arg0, int arg1);

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 92
        // Числовые константы: -2147483648
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.get, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.c, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.mustReturnNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 109
        // Числовые константы: -2147483648
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.acceptOnIndex, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.get, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.mustReturnNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.last, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 107
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.add и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.shiftKeys, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.set, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.remove и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.last, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.hasNext, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Object2ObjectOpenHashMap$MapIterator(com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap arg0, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
