package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2DoubleOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Reference2DoubleOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.objects.ReferenceArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Reference2DoubleOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 92
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.get, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 102
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.wrapped, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ReferenceArrayList.set, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap.removeDouble и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Reference2DoubleOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap arg0, it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2DoubleOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
