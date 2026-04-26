package com.viaversion.viaversion.libs.flare;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/flare/SyncMapImpl$EntryIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SyncMapImpl$EntryIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private final java.util.Iterator backingIterator;
    private java.util.Map$Entry next;
    private java.util.Map$Entry current;
    final com.viaversion.viaversion.libs.flare.SyncMapImpl this$0;

    // ========== МЕТОДЫ ==========

    SyncMapImpl$EntryIterator(com.viaversion.viaversion.libs.flare.SyncMapImpl arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.flare.SyncMapImpl$EntryIterator.advance
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl$EntryIterator.this$0, com.viaversion.viaversion.libs.flare.SyncMapImpl$EntryIterator.backingIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl$EntryIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map$Entry next() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.flare.SyncMapImpl$EntryIterator.advance
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl$EntryIterator.next, com.viaversion.viaversion.libs.flare.SyncMapImpl$EntryIterator.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.util.Map$Entry.getKey, com.viaversion.viaversion.libs.flare.SyncMapImpl.remove
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl$EntryIterator.current, com.viaversion.viaversion.libs.flare.SyncMapImpl$EntryIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue, com.viaversion.viaversion.libs.flare.SyncMap$ExpungingEntry.get, java.util.Map$Entry.getKey
        // Доступ к полям: com.viaversion.viaversion.libs.flare.SyncMapImpl$EntryIterator.next, com.viaversion.viaversion.libs.flare.SyncMapImpl$EntryIterator.backingIterator, com.viaversion.viaversion.libs.flare.SyncMapImpl$EntryIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.flare.SyncMapImpl$EntryIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
