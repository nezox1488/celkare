package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2IntLinkedOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Char2IntLinkedOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    protected Char2IntLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Char2IntLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap arg0, char arg1) {
        // Байткод инструкций: 121
        // Строковые константы: "The key ", " does not belong to this map.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.NoSuchElementException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.index, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextEntry() {
        // Байткод инструкций: 38
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap.link, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap.link, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 243
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.index, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.hasPrevious, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void set(it.unimi.dsi.fastutil.chars.Char2IntMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(it.unimi.dsi.fastutil.chars.Char2IntMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Char2IntLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap arg0, char arg1, it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntLinkedOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
