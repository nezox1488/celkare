package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2LongOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Reference2LongOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.objects.ReferenceArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Reference2LongOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 92
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.get, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 102
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.wrapped, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ReferenceArrayList.set, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap.removeLong и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Reference2LongOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap arg0, it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2LongOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
