package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ReferenceLinkedOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ReferenceLinkedOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.objects.ObjectListIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    ReferenceLinkedOpenHashSet$SetIterator(it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ReferenceLinkedOpenHashSet$SetIterator(it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet arg0, java.lang.Object arg1) {
        // Байткод инструкций: 125
        // Строковые константы: "The key ", " does not belong to this set.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.NoSuchElementException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.link, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object previous() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.link, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.index, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 243
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.index, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
