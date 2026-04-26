package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectLinkedOpenCustomHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectLinkedOpenCustomHashSet$SetIterator implements it.unimi.dsi.fastutil.objects.ObjectListIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet this$0;

    // ========== МЕТОДЫ ==========

    ObjectLinkedOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ObjectLinkedOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet arg0, java.lang.Object arg1) {
        // Байткод инструкций: 135
        // Строковые константы: "The key ", " does not belong to this set.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.Hash$Strategy.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object previous() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.index, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 245
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.index, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
