package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/Object2IntOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Object2IntOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList wrapped;
    final com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Object2IntOpenHashMap$MapIterator(com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.pos, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.last, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void acceptOnIndex(java.lang.Object arg0, int arg1);

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 92
        // Числовые константы: -2147483648
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.get, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.c, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.mustReturnNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 109
        // Числовые константы: -2147483648
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.acceptOnIndex, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.get, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.mustReturnNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.last, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 101
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.<init>, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.add и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.wrapped, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.shiftKeys, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrayList.set, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.removeInt и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.last, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.hasNext, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Object2IntOpenHashMap$MapIterator(com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap arg0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
