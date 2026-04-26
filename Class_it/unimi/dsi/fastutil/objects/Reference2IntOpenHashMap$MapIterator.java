package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2IntOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Reference2IntOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.objects.ReferenceArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Reference2IntOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 92
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.get, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 102
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.wrapped, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ReferenceArrayList.set, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.removeInt и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Reference2IntOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap arg0, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
