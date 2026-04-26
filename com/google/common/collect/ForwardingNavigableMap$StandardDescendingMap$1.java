package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingNavigableMap$StandardDescendingMap$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ForwardingNavigableMap$StandardDescendingMap$1 implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private java.util.Map$Entry toRemove;
    private java.util.Map$Entry nextOrNull;
    final com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap this$1;

    // ========== МЕТОДЫ ==========

    ForwardingNavigableMap$StandardDescendingMap$1(com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap.forward, java.util.NavigableMap.lastEntry
        // Доступ к полям: com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap$1.this$1, com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap$1.toRemove, com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap$1.nextOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap$1.nextOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map$Entry next() {
        // Байткод инструкций: 44
        // Вызовы методов: com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap$1.hasNext, java.util.NoSuchElementException.<init>, com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap.forward, java.util.Map$Entry.getKey, java.util.NavigableMap.lowerEntry
        // Доступ к полям: com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap$1.nextOrNull, com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap$1.toRemove, com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap$1.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkRemove, com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap.forward, java.util.Map$Entry.getKey, java.util.NavigableMap.remove
        // Доступ к полям: com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap$1.toRemove, com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap$1.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingNavigableMap$StandardDescendingMap$1.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
