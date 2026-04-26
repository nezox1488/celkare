package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/LinkedHashMultimap$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LinkedHashMultimap$1 implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    com.google.common.collect.LinkedHashMultimap$ValueEntry nextEntry;
    com.google.common.collect.LinkedHashMultimap$ValueEntry toRemove;
    final com.google.common.collect.LinkedHashMultimap this$0;

    // ========== МЕТОДЫ ==========

    LinkedHashMultimap$1(com.google.common.collect.LinkedHashMultimap arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.LinkedHashMultimap.access$300
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$1.this$0, com.google.common.collect.LinkedHashMultimap$ValueEntry.successorInMultimap, com.google.common.collect.LinkedHashMultimap$1.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap.access$300
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$1.nextEntry, com.google.common.collect.LinkedHashMultimap$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map$Entry next() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$1.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$1.nextEntry, com.google.common.collect.LinkedHashMultimap$1.toRemove, com.google.common.collect.LinkedHashMultimap$ValueEntry.successorInMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkRemove, com.google.common.collect.LinkedHashMultimap$ValueEntry.getKey, com.google.common.collect.LinkedHashMultimap$ValueEntry.getValue, com.google.common.collect.LinkedHashMultimap.remove
        // Доступ к полям: com.google.common.collect.LinkedHashMultimap$1.toRemove, com.google.common.collect.LinkedHashMultimap$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.LinkedHashMultimap$1.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
