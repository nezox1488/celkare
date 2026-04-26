package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/Object2IntLinkedOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class Object2IntLinkedOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    abstract void acceptOnIndex(java.lang.Object arg0, int arg1);

    protected Object2IntLinkedOpenHashMap$MapIterator(com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.prev, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.next, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.curr, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Object2IntLinkedOpenHashMap$MapIterator(com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 124
        // Строковые константы: "The key ", " does not belong to this map.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.NoSuchElementException.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.prev, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.next, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.curr, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.index, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.prev, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.next, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextEntry() {
        // Байткод инструкций: 38
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.next, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.curr, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.link, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.prev, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.curr, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.link, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.hasNext, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.acceptOnIndex
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.next, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.curr, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.link, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 252
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.curr, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.prev, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.index, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.this$0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.hasNext, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.hasPrevious, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void set(com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Object2IntLinkedOpenHashMap$MapIterator(com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap arg0, java.lang.Object arg1, com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntLinkedOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
