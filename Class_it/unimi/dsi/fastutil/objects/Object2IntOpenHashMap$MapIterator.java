package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Object2IntOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.objects.ObjectArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Object2IntOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 92
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayList.get, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 101
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ObjectArrayList.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.wrapped, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ObjectArrayList.set, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap.removeInt и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Object2IntOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap arg0, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
