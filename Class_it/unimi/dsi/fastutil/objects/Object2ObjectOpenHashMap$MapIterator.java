package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2ObjectOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Object2ObjectOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.objects.ObjectArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Object2ObjectOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 92
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayList.get, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 107
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ObjectArrayList.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ObjectArrayList.set, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Object2ObjectOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap arg0, it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
