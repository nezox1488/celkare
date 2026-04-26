package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2ObjectOpenCustomHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Object2ObjectOpenCustomHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.objects.ObjectArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Object2ObjectOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.pos, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 98
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayList.get, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.c, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 110
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ObjectArrayList.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap.mask, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ObjectArrayList.set, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Object2ObjectOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap arg0, it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
