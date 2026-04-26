package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/ObjectLinkedOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ObjectLinkedOpenHashSet$SetIterator implements com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    ObjectLinkedOpenHashSet$SetIterator(com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.prev, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.curr, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ObjectLinkedOpenHashSet$SetIterator(com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet arg0, java.lang.Object arg1) {
        // Байткод инструкций: 125
        // Строковые константы: "The key ", " does not belong to this set.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.NoSuchElementException.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.prev, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.curr, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 42
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.curr, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object previous() {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.prev, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.curr, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.index, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.prev, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.next, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 242
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.fixPointers и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.curr, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.prev, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.index, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
