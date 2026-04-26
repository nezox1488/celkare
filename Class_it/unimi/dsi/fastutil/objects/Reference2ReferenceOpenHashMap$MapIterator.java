package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2ReferenceOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Reference2ReferenceOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.objects.ReferenceArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Reference2ReferenceOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 92
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.get, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 108
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ReferenceArrayList.set, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Reference2ReferenceOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap arg0, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
