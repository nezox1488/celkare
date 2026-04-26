package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2BooleanLinkedOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Reference2BooleanLinkedOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    protected Reference2BooleanLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Reference2BooleanLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 124
        // Строковые константы: "The key ", " does not belong to this map.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.NoSuchElementException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.index, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextEntry() {
        // Байткод инструкций: 38
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 253
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.index, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.hasPrevious, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void set(it.unimi.dsi.fastutil.objects.Reference2BooleanMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(it.unimi.dsi.fastutil.objects.Reference2BooleanMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Reference2BooleanLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap arg0, java.lang.Object arg1, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
