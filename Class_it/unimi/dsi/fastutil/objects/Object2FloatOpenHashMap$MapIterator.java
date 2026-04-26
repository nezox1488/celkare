package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2FloatOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Object2FloatOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.objects.ObjectArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Object2FloatOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 92
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayList.get, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 101
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ObjectArrayList.<init>, it.unimi.dsi.fastutil.objects.ObjectArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.wrapped, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ObjectArrayList.set, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap.removeFloat и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Object2FloatOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap arg0, it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
