package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2ReferenceOpenCustomHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Reference2ReferenceOpenCustomHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.objects.ReferenceArrayList wrapped;
    final it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Reference2ReferenceOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.pos, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 99
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.get, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.c, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 111
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceArrayList.<init>, it.unimi.dsi.fastutil.objects.ReferenceArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.objects.ReferenceArrayList.set, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Reference2ReferenceOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap arg0, it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenCustomHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
