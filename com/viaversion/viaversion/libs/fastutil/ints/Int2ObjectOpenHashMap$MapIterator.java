package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/Int2ObjectOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Int2ObjectOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    com.viaversion.viaversion.libs.fastutil.ints.IntArrayList wrapped;
    final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Int2ObjectOpenHashMap$MapIterator(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.pos, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.last, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void acceptOnIndex(java.lang.Object arg0, int arg1);

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 90
        // Числовые константы: -2147483648
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.getInt, com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.c, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.mustReturnNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 107
        // Числовые константы: -2147483648
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.acceptOnIndex, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.getInt, com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.mustReturnNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.last, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 106
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.add и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.shiftKeys, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.getInt, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.remove и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.last, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.hasNext, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Int2ObjectOpenHashMap$MapIterator(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap arg0, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
